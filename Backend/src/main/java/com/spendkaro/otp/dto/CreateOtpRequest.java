package com.spendkaro.otp.dto;

import com.spendkaro.otp.entity.OtpType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateOtpRequest(

        @NotNull(message = "User is required")
        Long userId,

        @NotBlank(message = "Otp is required")
        @Size(min = 6, max = 6, message = "Otp must be 6 characters long")
        String otpHash,

        @NotNull(message = "Otp type is required")
        OtpType type

) {
}
