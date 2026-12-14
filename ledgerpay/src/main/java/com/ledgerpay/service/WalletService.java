package com.ledgerpay.service;
import com.ledgerpay.dto.WalletResponse;
import com.ledgerpay.entity.Wallet;
import com.ledgerpay.enums.TransactionType;
import com.ledgerpay.repository.UserRepository;
import com.ledgerpay.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final TransactionAuditService transactionAuditService;

    public WalletService(
            WalletRepository walletRepository,
            UserRepository userRepository,
            TransactionAuditService transactionAuditService) {

        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
        this.transactionAuditService = transactionAuditService;
    }

    public WalletResponse getWalletBalance(String email) {

        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"))
                .getId();

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        return new WalletResponse(
                wallet.getBalance(),
                wallet.getCurrency()
        );
    }

    @Transactional
    public WalletResponse deposit(String email, BigDecimal amount) {

        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"))
                .getId();

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        wallet.deposit(amount);

        walletRepository.save(wallet);

        transactionAuditService.recordSuccessfulTransaction(
                wallet.getId(),
                amount,
                TransactionType.DEPOSIT,
                generateReference()
        );

        return new WalletResponse(
                wallet.getBalance(),
                wallet.getCurrency()
        );
    }

    @Transactional
    public WalletResponse withdraw(String email, BigDecimal amount) {

        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"))
                .getId();

        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Wallet not found"));

        try {
            wallet.withdraw(amount);
        } catch (IllegalArgumentException exception) {

            // Record valid withdrawal attempts that fail.
            if (amount != null &&
                    amount.compareTo(BigDecimal.ZERO) > 0) {

                transactionAuditService.recordFailedTransaction(
                        wallet.getId(),
                        amount,
                        TransactionType.WITHDRAWAL,
                        generateReference(),
                        exception.getMessage()
                );
            }

            throw exception;
        }

        walletRepository.save(wallet);

        transactionAuditService.recordSuccessfulTransaction(
                wallet.getId(),
                amount,
                TransactionType.WITHDRAWAL,
                generateReference()
        );

        return new WalletResponse(
                wallet.getBalance(),
                wallet.getCurrency()
        );
    }

    private String generateReference() {
        return "TXN-" + UUID.randomUUID();
    }
}
