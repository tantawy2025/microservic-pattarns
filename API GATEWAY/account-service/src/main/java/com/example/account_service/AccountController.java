package com.example.account_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    @GetMapping("/accounts/info")
    public String getAccountInfo() {
        return "Account Info from Account Service";
    }
}
