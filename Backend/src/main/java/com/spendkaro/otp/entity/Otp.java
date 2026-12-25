package com.spendkaro.otp.entity;

import com.spendkaro.common.entity.BaseEntity;
import com.spendkaro.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(
        name = "otps",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_otps_user_type",
                        columnNames = {"user_id", "type"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_otps_expiry",
                        columnList = "expires_at"
                )
        }
)
public class Otp extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_otps_user"), nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "otp_hash", length = 100, nullable = false)
    private String otpHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", length = 30, nullable = false)
    private OtpType type;

    @Column(name = "attempts", nullable = false)
    private int attempts = 0;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

}
