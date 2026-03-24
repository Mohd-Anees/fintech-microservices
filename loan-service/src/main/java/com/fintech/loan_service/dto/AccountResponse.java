package com.fintech.loan_service.dto;

import lombok.Data;

@Data
public class AccountResponse {

    private Long id;
    private String accountNumber;
    private Long customerId;
    private Double balance;
}
