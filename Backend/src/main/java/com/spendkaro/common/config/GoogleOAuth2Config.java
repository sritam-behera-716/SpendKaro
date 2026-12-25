package com.spendkaro.common.config;

import com.google.auth.oauth2.UserCredentials;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GoogleOAuth2Config {

    @Value("${app.mail.client-id}")
    private String clientId;

    @Value("${app.mail.client-secret}")
    private String clientSecret;

    @Value("${app.mail.refresh-token}")
    private String refreshToken;

    @Bean
    public UserCredentials googleCredentials() {
        return UserCredentials.newBuilder()
                .setClientId(clientId)
                .setClientSecret(clientSecret)
                .setRefreshToken(refreshToken)
                .build();
    }
}
