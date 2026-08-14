package com.mysite.sbb.global.security.admin;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.domain.user.repository.SiteUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public final class Admin extends SiteUser {
    private final SiteUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public void createAdminIfNotExists(
            String username, String password, String email) {
        if (!repository.existsByEmail(email)) {
            SiteUser admin = of(
                    email,
                    username,
                    passwordEncoder.encode(password),
                    UserRole.ROLE_ADMIN);
            repository.save(admin);
        }
    }

}
