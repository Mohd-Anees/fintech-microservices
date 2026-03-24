package com.fintech.loan_service.client;


import com.fintech.loan_service.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {

    @GetMapping("/accounts/{accountNumber}")
    AccountResponse getAccount(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable String accountNumber
    );

    @PutMapping("/accounts/update-balance")
    void updateBalance(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam String accountNumber,
            @RequestParam Double amount
    );
}
