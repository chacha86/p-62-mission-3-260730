package com.mysite.sbb.domain.user.service;

import com.mysite.sbb.domain.user.dto.CreateUserRequest;
import com.mysite.sbb.global.exception.DataNotFoundException;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder pwdEncoder;

    @Transactional
    public SiteUser create(CreateUserRequest request) {
        SiteUser user = new SiteUser(request.username(),
                pwdEncoder.encode(request.password1()), request.email());
        return userRepository.save(user);
    }

    public SiteUser authenticate(String email, String rawPwd) {
        SiteUser user = userRepository.findByEmail(email).orElseThrow(() ->
                new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        if (!pwdEncoder.matches(rawPwd, user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        return user;
    }

    public SiteUser getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new DataNotFoundException("siteUser를 찾을 수 없습니다."));
    }

    public SiteUser getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new DataNotFoundException("siteUser를 찾을 수 없습니다."));
    }
}
