package com.mysite.sbb.domain.mail.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailServiceImpl implements MailService{
    private final JavaMailSender javaMailSender;
    private final SpringTemplateEngine templateEngine;

    @Async("mailExecutor")
    @Override
    public void sendVerificationEmail(String toEmail, String subject, String code) {
        try {
            log.info("이메일 발송 시작 -> 수신자: {}", toEmail);

            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true,
                    "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject(subject);

            Context context = new Context();
            context.setVariable("code", code);

            String htmlContent = templateEngine.process(
                    "email-verification", context);
            helper.setText(htmlContent, true);

            javaMailSender.send(message);
            log.info("이메일 발송 완료 -> 수신자: {}", toEmail);

        } catch (MessagingException e) {
            log.error("이메일 발송 실패 -> 수신자: {}, 에러: {}",
                    toEmail, e.getMessage(), e);
        }
    }
}
