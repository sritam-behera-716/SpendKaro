package com.spendkaro.auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;

@Service
public class JwtService {

    private final SecretKey signInKey;
    private final Long expirationMs;

    public JwtService(@Value("${app.jwt.secret}") String secretKey, @Value("${app.jwt.expiration-ms}") Long expirationMs) {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        this.signInKey = Keys.hmacShaKeyFor(keyBytes);
        this.expirationMs = expirationMs;
    }

    public String generateToken(String email) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(email)
                .issuedAt(java.util.Date.from(now))
                .expiration(java.util.Date.from(now.plusMillis(expirationMs))) // 1 day expiration time
                .signWith(signInKey)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, String email) {
        Claims claims = extractClaims(token);
        return email.equals(claims.getSubject()) && claims.getExpiration().toInstant().isAfter(Instant.now());
    }

    private Claims extractClaims(String token) {
        return Jwts.parser().verifyWith(signInKey).build().parseSignedClaims(token).getPayload();
    }

    public long getExpirationSeconds() {
        return expirationMs / 1000;
    }
}
