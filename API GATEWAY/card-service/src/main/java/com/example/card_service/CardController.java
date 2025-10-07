package com.example.card_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardController {

    @GetMapping("/cards/info")
    public String getCardInfo() {
        return "Card Info from Card Service";
    }
}
