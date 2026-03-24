package com.fintech.account_service.dto;

import com.fintech.account_service.enumtype.AccountType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    @Min(value = 0, message = "Initial balance cannot be negative")
    private Double initialBalance;
}

