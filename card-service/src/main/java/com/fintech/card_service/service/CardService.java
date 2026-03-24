package com.fintech.card_service.service;

import com.fintech.card_service.entity.Card;
import com.fintech.card_service.repository.CardRepository;
import com.fintech.card_service.util.CardNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    // Issue Card
    public Card issueCard(Card card) {
        card.setCardNumber(CardNumberGenerator.generateCardNumber());
        card.setStatus("ACTIVE");
        return cardRepository.save(card);
    }

    // Get Card
    public Card getCard(String cardNumber) {
        return cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }

    // Block Card
    public Card blockCard(String cardNumber) {

        Card card = getCard(cardNumber);
        card.setStatus("BLOCKED");

        return cardRepository.save(card);
    }
}