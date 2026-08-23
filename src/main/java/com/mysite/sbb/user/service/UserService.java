package com.mysite.sbb.user.service;

import com.mysite.sbb.DataNotFoundException;
import com.mysite.sbb.user.entity.SiteUser;
import com.mysite.sbb.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // 회원가입
    public SiteUser create(String username, String password, String email) {
        SiteUser user = new SiteUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(this.passwordEncoder.encode(password));
        this.userRepository.save(user);
        return user;
    }

    // 회원 조회
    public SiteUser getUser(String username) {
        Optional<SiteUser> siteUser = this.userRepository.findByUsername(username);
        if (siteUser.isPresent()) {
            return siteUser.get();
        } else {
            throw new DataNotFoundException("siteuser not found");
        }
    }

    // 임시 비밀번호 발급 (8자리 랜덤 생성 후 DB 암호화 저장, 평문 반환)
    public String resetTempPassword(String username, String email) {
        SiteUser user = this.userRepository.findByUsernameAndEmail(username, email)
                .orElseThrow(() -> new DataNotFoundException("일치하는 사용자 정보를 찾을 수 없습니다."));

        String tempPassword = UUID.randomUUID().toString().substring(0, 8);
        user.setPassword(this.passwordEncoder.encode(tempPassword));
        this.userRepository.save(user);

        return tempPassword;
    }

    // 현재 비밀번호 일치 검증
    public boolean isPasswordMatch(SiteUser user, String rawPassword) {
        return this.passwordEncoder.matches(rawPassword, user.getPassword());
    }

    // 새 비밀번호로 변경
    public void modifyPassword(SiteUser user, String newPassword) {
        user.setPassword(this.passwordEncoder.encode(newPassword));
        this.userRepository.save(user);
    }
}