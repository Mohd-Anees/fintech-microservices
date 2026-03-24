package com.fintech.card_service.dto;

import lombok.Data;

@Data
public class CardRequest {

    private String accountNumber;

    private String cardType; // DEBIT / CREDIT
}
