package com.fintech.card_service.client;

import com.fintech.card_service.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {

    @GetMapping("/accounts/{accountNumber}")
    AccountResponse getAccount(@PathVariable String accountNumber);

}
