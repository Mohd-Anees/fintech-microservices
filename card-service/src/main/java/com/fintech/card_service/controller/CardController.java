package com.fintech.card_service.controller;

import com.fintech.card_service.entity.Card;
import com.fintech.card_service.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping("/issue")
    public Card issueCard(@RequestBody Card card) {
        return cardService.issueCard(card);
    }

    @GetMapping("/{cardNumber}")
    public Card getCard(@PathVariable String cardNumber) {
        return cardService.getCard(cardNumber);
    }

    @PutMapping("/block/{cardNumber}")
    public Card blockCard(@PathVariable String cardNumber) {
        return cardService.blockCard(cardNumber);
    }
}
