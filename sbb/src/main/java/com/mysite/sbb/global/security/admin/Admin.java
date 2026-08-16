package com.mysite.sbb.global.security.admin;

import com.mysite.sbb.domain.user.dto.request.LocalSignUpRequest;
import com.mysite.sbb.domain.user.entity.AuthProvider;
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

    public void createAdminIfNotExists(LocalSignUpRequest request) {
        if (!repository.existsByEmail(request.email())) {
            SiteUser admin = SiteUser.builder()
                            .email(request.email())
                            .username(request.username())
                            .password(passwordEncoder.encode(request.rawPassword()))
                            .role(UserRole.ROLE_ADMIN)
                            .authProvider(AuthProvider.LOCAL)
                            .build();
            repository.save(admin);
        }
    }

}
