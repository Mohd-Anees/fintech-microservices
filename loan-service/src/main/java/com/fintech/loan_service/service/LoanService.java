package com.fintech.loan_service.service;

import com.fintech.loan_service.client.AccountClient;
import com.fintech.loan_service.client.NotificationClient;
import com.fintech.loan_service.dto.ApplyLoanRequest;
import com.fintech.loan_service.dto.ApplyLoanResponse;
import com.fintech.loan_service.dto.LoanResponse;
import com.fintech.loan_service.dto.NotificationRequest;
import com.fintech.loan_service.entity.EmiSchedule;
import com.fintech.loan_service.entity.Loan;
import com.fintech.loan_service.entity.LoanPolicy;
import com.fintech.loan_service.enumtype.EmiStatus;
import com.fintech.loan_service.enumtype.LoanStatus;
import com.fintech.loan_service.repository.EmiRepository;
import com.fintech.loan_service.repository.LoanPolicyRepository;
import com.fintech.loan_service.repository.LoanRepository;
import com.fintech.loan_service.util.EmiCalculator;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;
    private final EmiRepository emiRepository;
    private final LoanPolicyRepository loanPolicyRepository;
    private final AccountClient accountClient;
    private final EmiCalculator emiCalculator;
    private final NotificationClient notificationClient;

    // Apply Loan
    public ApplyLoanResponse applyLoan(ApplyLoanRequest request) {

        LoanPolicy policy = loanPolicyRepository
                .findByLoanType(request.getLoanType())
                .orElseThrow(() -> new RuntimeException("Loan policy not found"));

        Loan loan = Loan.builder()
                .customerId(request.getCustomerId())
                .accountNumber(request.getAccountNumber())
                .loanType(request.getLoanType())
                .principalAmount(request.getAmount())
                .interestRate(policy.getInterestRate())
                .tenureMonths(request.getTenureMonths())
                .remainingPrincipal(request.getAmount())
                .status(LoanStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        loanRepository.save(loan);

        return new ApplyLoanResponse(loan.getId(), loan.getStatus());
    }

    // Approve Loan
    @Transactional
    public void approveLoan(String authHeader, Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        LoanPolicy policy = loanPolicyRepository
                .findByLoanType(loan.getLoanType())
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        // Validate account
        accountClient.getAccount(authHeader, loan.getAccountNumber());

        // Processing fee
        double processingFee =
                loan.getPrincipalAmount() * policy.getProcessingFeePercent() / 100;

        double disbursedAmount =
                loan.getPrincipalAmount() - processingFee;

        // Credit loan amount
        accountClient.updateBalance(
                authHeader,
                loan.getAccountNumber(),
                disbursedAmount
        );

        // Calculate EMI
        double emi = emiCalculator.calculateEmi(
                loan.getPrincipalAmount(),
                loan.getInterestRate(),
                loan.getTenureMonths()
        );

        double remaining = loan.getPrincipalAmount();

        for (int i = 1; i <= loan.getTenureMonths(); i++) {

            double interest = remaining * (loan.getInterestRate() / 12 / 100);
            double principal = emi - interest;

            remaining -= principal;

            EmiSchedule emiSchedule = EmiSchedule.builder()
                    .loanId(loan.getId())
                    .emiNumber(i)
                    .dueDate(LocalDate.now().plusMonths(i))
                    .emiAmount(emi)
                    .principalComponent(principal)
                    .interestComponent(interest)
                    .remainingPrincipal(remaining)
                    .paidAmount(0.0)
                    .status(EmiStatus.PENDING)
                    .build();

            emiRepository.save(emiSchedule);
        }

        loan.setStatus(LoanStatus.APPROVED);
        loan.setApprovedAt(LocalDateTime.now());

        loanRepository.save(loan);

        // 🔔 Send Notification
        notificationClient.sendNotification(
                new NotificationRequest(
                        loan.getCustomerId(),
                        "Your loan of ₹" + loan.getPrincipalAmount() + " has been approved.",
                        "EMAIL"
                )
        );
    }

    // Pay EMI
    @Transactional
    public void payEmi(String authHeader, Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        EmiSchedule emi = emiRepository
                .findFirstByLoanIdAndStatusInOrderByEmiNumberAsc(
                        loanId,
                        List.of(EmiStatus.PENDING, EmiStatus.PARTIAL))
                .orElseThrow(() -> new RuntimeException("No EMI pending"));

        double remaining = emi.getEmiAmount() - emi.getPaidAmount();

        // Deduct from account
        accountClient.updateBalance(
                authHeader,
                loan.getAccountNumber(),
                -remaining
        );

        emi.setPaidAmount(emi.getEmiAmount());
        emi.setStatus(EmiStatus.PAID);

        emiRepository.save(emi);

        // 🔔 Send Notification
        notificationClient.sendNotification(
                new NotificationRequest(
                        loan.getCustomerId(),
                        "Your EMI payment of ₹" + emi.getEmiAmount() + " has been received.",
                        "EMAIL"
                )
        );
    }

    // Prepay Loan
    @Transactional
    public void prepayLoan(String authHeader, Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        LoanPolicy policy = loanPolicyRepository
                .findByLoanType(loan.getLoanType())
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        double penalty =
                loan.getRemainingPrincipal() *
                        policy.getPrepaymentPenaltyPercent() / 100;

        double total = loan.getRemainingPrincipal() + penalty;

        accountClient.updateBalance(
                authHeader,
                loan.getAccountNumber(),
                -total
        );

        loan.setStatus(LoanStatus.CLOSED);
        loan.setClosedAt(LocalDateTime.now());
        loan.setRemainingPrincipal(0.0);

        loanRepository.save(loan);

        // 🔔 Send Notification
        notificationClient.sendNotification(
                new NotificationRequest(
                        loan.getCustomerId(),
                        "Your loan has been closed successfully.",
                        "EMAIL"
                )
        );

        List<EmiSchedule> emis = emiRepository.findByLoanId(loanId);

        emis.stream()
                .filter(e -> e.getStatus() == EmiStatus.PENDING)
                .forEach(e -> e.setStatus(EmiStatus.CANCELLED));

        emiRepository.saveAll(emis);
    }

    public List<LoanResponse> getUserLoans(Long customerId) {

        List<Loan> loans = loanRepository.findByCustomerId(customerId);

        return loans.stream()
                .map(loan -> LoanResponse.builder()
                        .loanId(loan.getId())
                        .loanType(loan.getLoanType())
                        .principalAmount(loan.getPrincipalAmount())
                        .interestRate(loan.getInterestRate())
                        .tenureMonths(loan.getTenureMonths())
                        .remainingPrincipal(loan.getRemainingPrincipal())
                        .status(loan.getStatus())
                        .createdAt(loan.getCreatedAt())
                        .build())
                .toList();
    }

    public List<EmiSchedule> getEmiSchedule(Long loanId) {
        return emiRepository.findByLoanId(loanId);
    }

    public List<LoanResponse> getPendingLoans() {

        List<Loan> loans = loanRepository.findByStatus(LoanStatus.PENDING);

        return loans.stream().map(loan ->
                LoanResponse.builder()
                        .loanId(loan.getId())
                        .loanType(loan.getLoanType())
                        .principalAmount(loan.getPrincipalAmount())
                        .interestRate(loan.getInterestRate())
                        .tenureMonths(loan.getTenureMonths())
                        .remainingPrincipal(loan.getRemainingPrincipal())
                        .status(loan.getStatus())
                        .build()
        ).toList();
    }
}