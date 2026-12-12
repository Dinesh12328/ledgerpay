package com.ledgerpay.dto;

import java.time.OffsetDateTime;

public class RegisterResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private OffsetDateTime createdAt;

    public RegisterResponse() {
    }

    public RegisterResponse(
            Long id,
            String fullName,
            String email,
            String phoneNumber,
            OffsetDateTime createdAt) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}


