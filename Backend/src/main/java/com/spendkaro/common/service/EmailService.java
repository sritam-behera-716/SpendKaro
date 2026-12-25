package com.spendkaro.common.service;

import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.UserCredentials;
import com.spendkaro.common.exception.email.EmailSendException;
import com.spendkaro.otp.entity.OtpType;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.nio.charset.StandardCharsets;
import java.util.Properties;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final UserCredentials credentials;
    private final SpringTemplateEngine templateEngine;

    @Value("${app.mail.username}")
    private String senderEmail;

    @Value("${spring.application.name}")
    private String appName;

    // Private reusable email-sending method
    private void sendEmail(String to, String subject, String text, String html) {
        try {
            // 1. Obtain OAuth2 access token
            credentials.refreshIfExpired();

            AccessToken token = credentials.getAccessToken();
            String accessToken = token != null ? token.getTokenValue() : null;

            // 2. Configure Gmail SMTP
            JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

            mailSender.setHost("smtp.gmail.com");
            mailSender.setPort(587);
            mailSender.setUsername(senderEmail);
            mailSender.setPassword(accessToken);

            Properties props = mailSender.getJavaMailProperties();

            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.auth.mechanisms", "XOAUTH2");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.starttls.required", "true");
            props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

            props.put("mail.smtp.auth.login.disable", "true");
            props.put("mail.smtp.auth.plain.disable", "true");

            // 3. Prepare email
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());

            helper.setFrom(senderEmail);
            helper.setTo(to);
            helper.setSubject(subject);

            if (html != null && !html.isBlank()) {
                helper.setText(text == null ? "" : text, html);
            } else {
                helper.setText(text == null ? "" : text);
            }

            // 4. Send email
            mailSender.send(message);

        } catch (Exception e) {
            throw new EmailSendException(e.getMessage());
        }
    }

    @Async("taskExecutor")
    public void sendEmailVerificationMail(String email, String fullName, String otp) {
        Context context = new Context();

        context.setVariable("username", fullName);
        context.setVariable("otp", otp);
        context.setVariable("expiryMinutes", 5);

        String htmlContent = templateEngine.process("otp-verification", context);

        String subject = "Verify Your Email - " + appName;
        String text = "Hello " + fullName + ", your verification OTP is: " + otp + ". It expires in 5 minutes.";

        sendEmail(email, subject, text, htmlContent);
    }

    @Async("taskExecutor")
    public void sendResendOtpMail(String email, String fullName, String otp, OtpType type) {
        String purpose = switch (type) {
            case EMAIL_VERIFICATION -> "Email verification";
            case PASSWORD_RESET -> "Password reset";
        };

        Context context = new Context();

        context.setVariable("username", fullName);
        context.setVariable("otp", otp);
        context.setVariable("expiryMinutes", 5);
        context.setVariable("purpose", purpose);

        String htmlContent = templateEngine.process("resend-otp-verification", context);

        String subject = switch (type) {
            case EMAIL_VERIFICATION -> "Verify Your Email - " + appName;
            case PASSWORD_RESET -> "Password Reset OTP - " + appName;
        };

        String text = "Hello " + fullName + ", your " + purpose.toLowerCase() + " OTP is: " + otp + ". It expires in 5 minutes.";

        sendEmail(email, subject, text, htmlContent);
    }
}
