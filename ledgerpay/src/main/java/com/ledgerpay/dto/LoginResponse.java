package com.ledgerpay.dto;

public class LoginResponse {
    private String message;
    private String tokenType;
    private String accessToken;

    public LoginResponse() {
    }

    public LoginResponse(String message, String tokenType, String accessToken) {
        this.message = message;
        this.tokenType = tokenType;
        this.accessToken = accessToken;
    }

    public String getMessage() {
        return message;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getAccessToken() {
        return accessToken;
    }
}
