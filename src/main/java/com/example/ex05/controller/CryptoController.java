package com.example.ex05.controller;

import com.example.ex05.service.CryptoTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/crypto")
public class CryptoController {

    @Autowired
    private CryptoTransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<Map<String, Object>> transferMoney(
            @RequestParam String walletAddress,
            @RequestParam double amount) {

        Map<String, Object> response = transactionService.performTransaction(walletAddress, amount);
        return ResponseEntity.ok(response);
    }
}