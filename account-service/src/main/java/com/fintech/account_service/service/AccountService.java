package com.fintech.account_service.service;

import com.fintech.account_service.dto.AccountResponse;
import com.fintech.account_service.dto.CreateAccountRequest;
import com.fintech.account_service.entity.Account;
import com.fintech.account_service.exception.AccountNotFoundException;
import com.fintech.account_service.repository.AccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    // Create Account
    public AccountResponse createAccount(CreateAccountRequest request) {

        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .customerId(request.getCustomerId())
                .balance(request.getInitialBalance() != null
                        ? request.getInitialBalance()
                        : 0.0)
                .accountType(request.getAccountType())
                .createdAt(LocalDateTime.now())
                .build();

        accountRepository.save(account);

        return mapToResponse(account);
    }

    // Get Accounts by Customer
    public List<AccountResponse> getAccountsByCustomer(Long customerId) {

        return accountRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Account by Account Number
    public AccountResponse getByAccountNumber(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        return mapToResponse(account);
    }

    // Update Balance (Transactional + Dirty Checking)
    @Transactional
    public void updateBalance(String accountNumber, Double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        // No save() needed (JPA dirty checking)
    }

    // Generate Account Number
    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }

    // Map Entity to DTO
    private AccountResponse mapToResponse(Account account) {
        return AccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .customerId(account.getCustomerId())
                .balance(account.getBalance())
                .accountType(account.getAccountType())
                .build();
    }
}