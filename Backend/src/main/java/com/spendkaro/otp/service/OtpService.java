package com.spendkaro.otp.service;

import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.otp.dto.CreateOtpRequest;
import com.spendkaro.otp.entity.Otp;
import com.spendkaro.otp.mapper.OtpMapper;
import com.spendkaro.otp.repository.OtpRepository;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final OtpMapper otpMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void createOtp(CreateOtpRequest request) {
        User user = userRepository.findById(request.userId()).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Otp otp = otpMapper.toEntity(request);
        otp.setUser(user);
        otp.setOtpHash(passwordEncoder.encode(request.otpHash()));
        otp.setExpiresAt(Instant.now().plus(5, ChronoUnit.MINUTES));
        otpRepository.save(otp);
    }
}
