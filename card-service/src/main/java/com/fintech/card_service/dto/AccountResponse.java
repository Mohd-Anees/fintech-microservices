package com.fintech.card_service.dto;

import lombok.Data;

@Data
public class AccountResponse {

    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private Double balance;
}
