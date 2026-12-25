package com.spendkaro.auth.dto;

import com.spendkaro.otp.entity.OtpType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmailVerificationRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        String email,

        @NotBlank(message = "Otp is required")
        @Size(min = 6, max = 6, message = "Otp must be 6 characters long")
        String otp,

        @NotNull(message = "Otp type is required")
        OtpType type

) {
}
