package com.fintech.account_service.controller;

import com.fintech.account_service.dto.AccountResponse;
import com.fintech.account_service.dto.CreateAccountRequest;
import com.fintech.account_service.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // Create Account
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AccountResponse> create(
            @Valid @RequestBody CreateAccountRequest request) {

        return ResponseEntity.ok(accountService.createAccount(request));
    }

    // Get Accounts by Customer
    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<List<AccountResponse>> getByCustomer(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                accountService.getAccountsByCustomer(customerId)
        );
    }

    // Get Account by Account Number
    @GetMapping("/{accountNumber}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<AccountResponse> getByAccountNumber(
            @PathVariable String accountNumber) {

        return ResponseEntity.ok(
                accountService.getByAccountNumber(accountNumber)
        );
    }

    // Update Balance
    @PutMapping("/update-balance")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<String> updateBalance(
            @RequestParam String accountNumber,
            @RequestParam Double amount) {

        accountService.updateBalance(accountNumber, amount);
        return ResponseEntity.ok("Balance updated successfully");
    }
}