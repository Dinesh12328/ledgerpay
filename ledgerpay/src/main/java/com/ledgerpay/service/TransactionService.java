
package com.ledgerpay.service;

import com.ledgerpay.dto.TransactionResponse;
import com.ledgerpay.entity.Transaction;
import com.ledgerpay.entity.Wallet;
import com.ledgerpay.repository.TransactionRepository;
import com.ledgerpay.repository.UserRepository;
import com.ledgerpay.repository.WalletRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            UserRepository userRepository,
            WalletRepository walletRepository) {

        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional(readOnly = true)
    public Page<TransactionResponse> getTransactionHistory(
            String email,
            Pageable pageable) {

        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"))
                .getId();

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        Page<Transaction> transactions =
                transactionRepository.findByWalletId(
                        wallet.getId(),
                        pageable
                );

        return transactions.map(transaction ->
                new TransactionResponse(
                        transaction.getAmount(),
                        transaction.getType(),
                        transaction.getStatus(),
                        transaction.getReference(),
                        transaction.getFailureReason(),
                        transaction.getCreatedAt()
                )
        );
    }
}
