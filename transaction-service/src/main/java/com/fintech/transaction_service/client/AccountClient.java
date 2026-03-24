package com.fintech.transaction_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {

    @PutMapping("/accounts/update-balance")
    void updateBalance(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam String accountNumber,
            @RequestParam Double amount
    );
}
