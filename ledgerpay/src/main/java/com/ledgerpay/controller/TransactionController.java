package com.ledgerpay.controller;

import com.ledgerpay.dto.TransactionResponse;
import com.ledgerpay.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public Page<TransactionResponse> getTransactionHistory(
            Authentication authentication,
            @PageableDefault(size = 10, sort = "createdAt")
            Pageable pageable) {

        String email = authentication.getName();

        return transactionService.getTransactionHistory(email, pageable);
    }
}