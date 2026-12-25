package com.spendkaro.auth.dto;

public record AuthResponse(String accessToken, String tokenType, long expiresIn) {
}
