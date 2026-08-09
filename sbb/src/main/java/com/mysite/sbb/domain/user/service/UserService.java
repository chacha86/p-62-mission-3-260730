package com.mysite.sbb.domain.user.service;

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
    public SiteUser create(String username, String password, String email) {
        SiteUser user = new SiteUser(username, pwdEncoder.encode(password), email);
        return userRepository.save(user);
    }

    public SiteUser getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new DataNotFoundException("siteUser를 찾을 수 없습니다."));
    }
}
