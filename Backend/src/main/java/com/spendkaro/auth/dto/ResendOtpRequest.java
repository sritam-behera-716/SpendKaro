package com.spendkaro.auth.dto;

import com.spendkaro.otp.entity.OtpType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ResendOtpRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        String email,

        @NotNull(message = "Otp type is required")
        OtpType type

) {
}
