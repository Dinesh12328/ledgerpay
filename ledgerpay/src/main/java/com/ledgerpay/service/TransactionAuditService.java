
package com.ledgerpay.service;

import com.ledgerpay.entity.Transaction;
import com.ledgerpay.entity.Wallet;
import com.ledgerpay.enums.TransactionStatus;
import com.ledgerpay.enums.TransactionType;
import com.ledgerpay.repository.TransactionRepository;
import com.ledgerpay.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionAuditService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;

    public TransactionAuditService(
            TransactionRepository transactionRepository,
            WalletRepository walletRepository) {

        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
    }

    // Records a successful transaction in the wallet operation's transaction.
    @Transactional
    public void recordSuccessfulTransaction(
            Long walletId,
            BigDecimal amount,
            TransactionType type,
            String reference) {

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        Transaction transaction = new Transaction();

        transaction.setWallet(wallet);
        transaction.setAmount(amount);
        transaction.setType(type);
        transaction.setStatus(TransactionStatus.SUCCESS);
        transaction.setReference(reference);

        transactionRepository.save(transaction);
    }

    // Records a failed transaction independently.
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordFailedTransaction(
            Long walletId,
            BigDecimal amount,
            TransactionType type,
            String reference,
            String failureReason) {

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        Transaction transaction = new Transaction();

        transaction.setWallet(wallet);
        transaction.setAmount(amount);
        transaction.setType(type);
        transaction.setStatus(TransactionStatus.FAILED);
        transaction.setReference(reference);
        transaction.setFailureReason(failureReason);

        transactionRepository.save(transaction);
    }
}
