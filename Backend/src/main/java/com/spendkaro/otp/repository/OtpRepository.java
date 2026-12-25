package com.spendkaro.otp.repository;

import com.spendkaro.otp.entity.Otp;
import com.spendkaro.otp.entity.OtpType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, Long> {
    Optional<Otp> findByUser_IdAndType(Long userId, OtpType type);
}
