package com.spendkaro.otp.repository;

import com.spendkaro.otp.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpRepository extends JpaRepository<Otp, Long> {
}
