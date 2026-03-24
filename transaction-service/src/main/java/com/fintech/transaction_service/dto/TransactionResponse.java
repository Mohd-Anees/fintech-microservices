package com.fintech.transaction_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    private String fromAccount;
    private String toAccount;
    private Double amount;
    private LocalDateTime timestamp;
}
