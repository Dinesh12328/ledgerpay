
package com.ledgerpay.controller;

import com.ledgerpay.dto.DepositRequest;
import com.ledgerpay.dto.WalletResponse;
import com.ledgerpay.dto.WithdrawalRequest;
import com.ledgerpay.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/deposit")
    public ResponseEntity<WalletResponse> deposit(
            Authentication authentication,
            @Valid @RequestBody DepositRequest request) {

        String email = authentication.getName();

        WalletResponse response =
                walletService.deposit(email, request.getAmount());

        return ResponseEntity.ok(response);
    }
    @PostMapping("/withdraw")
    public ResponseEntity<WalletResponse> withdraw(Authentication authentication
            ,@Valid @RequestBody WithdrawalRequest request){
        String email = authentication.getName();
        WalletResponse response =
                walletService.withdraw(email, request.getAmount());
        return ResponseEntity.ok(response);

    }
}
