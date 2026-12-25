package com.spendkaro.auth.dto;

import com.spendkaro.user.dto.UserResponse;

public record EmailVerificationResponse(
        String message,
        UserResponse user
) {
}