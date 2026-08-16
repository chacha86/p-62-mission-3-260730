package com.mysite.sbb.domain.user.service;

import com.mysite.sbb.domain.mail.service.MailService;
import com.mysite.sbb.domain.user.dto.request.ResetPasswordRequest;
import com.mysite.sbb.domain.user.dto.request.VerifyMailCodeRequest;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.repository.SiteUserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final String RESET_TOKEN_PREFIX = "RESET_TOKEN: ";

    private final SiteUserRepository siteUserRepository;
    private final MailService mailService;
    private final RedisTemplate<String, String> redisTemplate;
    private final PasswordEncoder passwordEncoder;

    public void sendVerificationCode(String email) {
        final int VERIFY_CODE_DURATION = 3;

        if (!siteUserRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("해당 이메일을 가진 사용자가 없습니다.");
        }

        String verificationCode = String.valueOf(
                ThreadLocalRandom.current().nextInt(100000, 1000000));

        redisTemplate.opsForValue().set(
                "AUTH: " + email, verificationCode,
                Duration.ofMinutes(VERIFY_CODE_DURATION));

        mailService.sendVerificationEmail(email,
                "[SBB] 비밀번호 재설정 인증번호",
                verificationCode);
    }

    public String verifyCode(VerifyMailCodeRequest request) {
        final int TOKEN_DURATION = 10;

        String savedCode = redisTemplate.opsForValue().get("AUTH: " + request.email());

        if (savedCode == null || !savedCode.equals(request.verifyCode())) {
            throw new IllegalArgumentException(
                    "인증번호가 일치하지 않거나 만료되었습니다.");
        }

        redisTemplate.delete("AUTH: " + request.email());

        String resetToken = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set(
                RESET_TOKEN_PREFIX + resetToken,
                request.email(),
                Duration.ofMinutes(TOKEN_DURATION));

        return resetToken;
    }

    @Transactional
    public SiteUser resetPassword(ResetPasswordRequest request) {
        String email = redisTemplate.opsForValue().get(
                RESET_TOKEN_PREFIX + request.resetToken());
        if (email == null) {
            throw new IllegalArgumentException("유효하지 않거나 만료된 요청입니다.");
        }

        SiteUser user = siteUserRepository.findByEmail(email).orElseThrow(() ->
                new EntityNotFoundException("사용자를 찾을 수 없습니다."));

        user.updatePassword(passwordEncoder.encode(request.newPassword()));

        redisTemplate.delete(RESET_TOKEN_PREFIX + request.resetToken());

        return siteUserRepository.save(user);
    }
}
