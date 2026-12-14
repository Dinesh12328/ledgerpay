
package com.ledgerpay.service;

import com.ledgerpay.dto.LoginRequest;
import com.ledgerpay.dto.LoginResponse;
import com.ledgerpay.dto.RegisterRequest;
import com.ledgerpay.dto.RegisterResponse;
import com.ledgerpay.entity.User;
import com.ledgerpay.entity.Wallet;
import com.ledgerpay.repository.UserRepository;
import com.ledgerpay.repository.WalletRepository;
import com.ledgerpay.security.JwtService;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public UserService(
            JwtService jwtService,
            UserRepository userRepository,
            WalletRepository walletRepository,
            PasswordEncoder passwordEncoder) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean isEmailAlreadyRegistered(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public RegisterResponse registerUser(RegisterRequest request) {

        if (isEmailAlreadyRegistered(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        String hashedPassword =
                passwordEncoder.encode(request.getPassword());

        User user = new User(
                request.getFullName(),
                request.getEmail(),
                hashedPassword,
                request.getPhoneNumber()
        );

        User savedUser = userRepository.save(user);

        Wallet wallet = new Wallet(savedUser.getId());

        walletRepository.save(wallet);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getPhoneNumber(),
                savedUser.getCreatedAt()
        );
    }

    public LoginResponse loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid email or password"
                        )
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new BadCredentialsException(
                    "Invalid email or password"
            );
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
                "Login successful",
                "Bearer",
                token
        );
    }
}
