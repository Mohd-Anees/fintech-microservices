package com.fintech.account_service.dto;

import com.fintech.account_service.enumtype.AccountType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {

    private Long id;
    private String accountNumber;
    private Long customerId;
    private Double balance;
    private AccountType accountType;
}

