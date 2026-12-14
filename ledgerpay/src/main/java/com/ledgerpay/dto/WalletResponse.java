package com.ledgerpay.dto;

import java.math.BigDecimal;

public class WalletResponse {
    private BigDecimal balance;
    private String currency;

    public WalletResponse(BigDecimal balance, String currency) {
        this.balance = balance;
        this.currency = currency;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }
}
