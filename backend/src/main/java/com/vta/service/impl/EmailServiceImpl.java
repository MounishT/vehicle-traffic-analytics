package com.vta.service.impl;

import com.vta.service.interfaces.EmailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
            log.info("Email sent to {}", to);
        } catch (Exception e) {
            log.error("Failed to send email to {}: {}", to, e.getMessage());
        }
    }

    @Override
    public void sendPasswordResetEmail(String to, String resetUrl) {
        String subject = "Password Reset - Vehicle Traffic Analytics";
        String body = String.format("""
            Hello,
            
            You requested a password reset. Click the link below to reset your password:
            
            %s
            
            This link will expire in 1 hour.
            
            If you did not request this, please ignore this email.
            
            Best regards,
            VTA Team
            """, resetUrl);
        sendEmail(to, subject, body);
    }

    @Override
    public void sendAlertEmail(String to, String alertMessage) {
        String subject = "Alert - Vehicle Traffic Analytics";
        sendEmail(to, subject, alertMessage);
    }
}
