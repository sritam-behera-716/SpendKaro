package com.spendkaro.user.dto;

import com.spendkaro.user.entity.AccountStatus;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        boolean emailVerified,
        AccountStatus status
) {
}
