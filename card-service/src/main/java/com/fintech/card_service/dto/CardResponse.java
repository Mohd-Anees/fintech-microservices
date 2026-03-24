package com.fintech.card_service.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CardResponse {

    private Long cardId;

    private String cardNumber;

    private String cardType;

    private String status;

    private String expiryDate;

    private String accountNumber;
}
