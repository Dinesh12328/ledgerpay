
package com.ledgerpay.controller;

import com.ledgerpay.dto.WalletResponse;
import com.ledgerpay.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping("/balance")
    public ResponseEntity<WalletResponse> getWalletBalance(
            Authentication authentication) {

        String email = authentication.getName();

        WalletResponse response =
                walletService.getWalletBalance(email);

        return ResponseEntity.ok(response);
    }
}
