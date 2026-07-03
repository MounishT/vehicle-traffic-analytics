package com.vta.service.interfaces;

public interface EmailService {
    void sendEmail(String to, String subject, String body);
    void sendPasswordResetEmail(String to, String resetUrl);
    void sendAlertEmail(String to, String alertMessage);
}
