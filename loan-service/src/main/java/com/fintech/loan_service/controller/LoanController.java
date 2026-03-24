package com.fintech.loan_service.controller;

import com.fintech.loan_service.dto.ApplyLoanRequest;
import com.fintech.loan_service.dto.ApplyLoanResponse;
import com.fintech.loan_service.dto.LoanResponse;
import com.fintech.loan_service.entity.EmiSchedule;
import com.fintech.loan_service.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    // Apply Loan
    @PostMapping("/apply")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApplyLoanResponse> applyLoan(
            @RequestBody ApplyLoanRequest request) {

        return ResponseEntity.ok(loanService.applyLoan(request));
    }

    // Approve Loan
    @PutMapping("/{loanId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> approveLoan(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable Long loanId) {

        loanService.approveLoan(authHeader, loanId);
        return ResponseEntity.ok("Loan Approved Successfully");
    }

    // Pay EMI
    @PostMapping("/{loanId}/pay-emi")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> payEmi(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable Long loanId) {

        loanService.payEmi(authHeader, loanId);
        return ResponseEntity.ok("EMI Payment Processed");
    }

    // Prepay Loan
    @PostMapping("/{loanId}/prepay")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> prepayLoan(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable Long loanId) {

        loanService.prepayLoan(authHeader, loanId);
        return ResponseEntity.ok("Loan Closed Successfully");
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LoanResponse>> getUserLoans(@PathVariable Long userId) {
        return ResponseEntity.ok(loanService.getUserLoans(userId));
    }

    @GetMapping("/{loanId}/emis")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<EmiSchedule>> getEmiSchedule(@PathVariable Long loanId) {
        return ResponseEntity.ok(loanService.getEmiSchedule(loanId));
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<LoanResponse>> getPendingLoans() {
        return ResponseEntity.ok(loanService.getPendingLoans());
    }


}