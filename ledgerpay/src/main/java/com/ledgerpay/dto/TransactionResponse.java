package com.ledgerpay.dto;

import com.ledgerpay.enums.TransactionStatus;
import com.ledgerpay.enums.TransactionType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class TransactionResponse {

    private BigDecimal amount;
    private TransactionType type;
    private TransactionStatus status;
    private String reference;
    private String failureReason;
    private OffsetDateTime createdAt;

    public TransactionResponse(
            BigDecimal amount,
            TransactionType type,
            TransactionStatus status,
            String reference,
            String failureReason,
            OffsetDateTime createdAt) {

        this.amount = amount;
        this.type = type;
        this.status = status;
        this.reference = reference;
        this.failureReason = failureReason;
        this.createdAt = createdAt;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getReference() {
        return reference;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}