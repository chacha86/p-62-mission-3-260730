package com.mysite.sbb.domain.mail.service;

public interface MailService {
    void sendVerificationEmail(String toEmail, String subject, String code);
}
