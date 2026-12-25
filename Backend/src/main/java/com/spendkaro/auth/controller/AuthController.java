package com.spendkaro.auth.controller;

import com.spendkaro.common.dto.ApiResponse;
import com.spendkaro.common.service.EmailService;
import com.spendkaro.common.util.OtpUtil;
import com.spendkaro.common.util.ResponseUtil;
import com.spendkaro.otp.dto.CreateOtpRequest;
import com.spendkaro.otp.entity.OtpType;
import com.spendkaro.otp.service.OtpService;
import com.spendkaro.user.dto.RegisterRequest;
import com.spendkaro.user.dto.UserResponse;
import com.spendkaro.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final OtpService otpService;
    private final EmailService emailService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse response = userService.createUser(request);

        String otp = OtpUtil.generateOtp();
        CreateOtpRequest otpRequest = new CreateOtpRequest(response.id(), otp, OtpType.EMAIL_VERIFICATION);
        otpService.createOtp(otpRequest);

        emailService.sendEmailVerificationMail(request.email(), request.fullName(), otp);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("User registered successfully", response));
    }

}
