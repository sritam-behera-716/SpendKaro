package com.spendkaro.auth.service;

import com.spendkaro.auth.dto.EmailVerificationRequest;
import com.spendkaro.auth.dto.EmailVerificationResponse;
import com.spendkaro.auth.dto.ResendOtpRequest;
import com.spendkaro.common.exception.otp.InvalidOtpException;
import com.spendkaro.common.exception.otp.MaxAttemptReachedException;
import com.spendkaro.common.exception.otp.OtpExpiredException;
import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.common.exception.user.EmailAlreadyVerifiedException;
import com.spendkaro.common.util.OtpUtil;
import com.spendkaro.otp.entity.Otp;
import com.spendkaro.otp.entity.OtpType;
import com.spendkaro.otp.repository.OtpRepository;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.mapper.UserMapper;
import com.spendkaro.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Transactional
    public EmailVerificationResponse verifyUserEmail(EmailVerificationRequest request) {
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.isEmailVerified()) {
            return new EmailVerificationResponse("Email is already verified", userMapper.toResponse(user));
        }

        Otp otp = otpRepository.findByUser_IdAndType(user.getId(), request.type()).orElseThrow(() -> new ResourceNotFoundException("Otp not found"));

        if (Instant.now().isAfter(otp.getExpiresAt())) {
            throw new OtpExpiredException("Otp has expired");
        }

        boolean isOtpValid = passwordEncoder.matches(request.otp(), otp.getOtpHash());
        if (!isOtpValid) {
            throw new InvalidOtpException("Invalid Otp");
        }

        user.setEmailVerified(true);
        userRepository.save(user);

        return new EmailVerificationResponse("Otp verified successfully", userMapper.toResponse(user));
    }

    @Transactional
    public Map<String, String> resendOtp(ResendOtpRequest request) {
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.isEmailVerified() && request.type() == OtpType.EMAIL_VERIFICATION) {
            throw new EmailAlreadyVerifiedException("User's email already verified");
        }

        Otp otp = otpRepository.findByUser_IdAndType(user.getId(), request.type()).orElseThrow(() -> new ResourceNotFoundException("Otp not found"));

        if (otp.getAttempts() == 5) {
            throw new MaxAttemptReachedException("Maximum attempt reached. Please try again later");
        }

        String newOtp = OtpUtil.generateOtp();

        otp.setOtpHash(passwordEncoder.encode(newOtp));
        otp.setAttempts(otp.getAttempts() + 1);
        otp.setExpiresAt(Instant.now().plus(5, ChronoUnit.MINUTES));
        otpRepository.save(otp);

        return Map.of("otp", newOtp, "fullName", user.getFullName());
    }
}
