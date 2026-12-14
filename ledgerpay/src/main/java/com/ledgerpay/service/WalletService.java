package com.ledgerpay.service;

import com.ledgerpay.dto.WalletResponse;
import com.ledgerpay.entity.Wallet;
import com.ledgerpay.repository.UserRepository;
import com.ledgerpay.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;

    public WalletService(WalletRepository walletRepository, UserRepository userRepository) {
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
    }
    public WalletResponse getWalletBalance(String email) {
        Long userId = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"))
                .getId();
        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));
        return new WalletResponse(
                wallet.getBalance(),
                wallet.getCurrency()
        );
    }
}
