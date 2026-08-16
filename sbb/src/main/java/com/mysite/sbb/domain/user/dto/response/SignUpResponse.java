package com.mysite.sbb.domain.user.dto.response;

import com.mysite.sbb.domain.user.entity.AuthProvider;
import com.mysite.sbb.domain.user.entity.SiteUser;

import java.time.LocalDateTime;

public record SignUpResponse(
        Long id,
        String username,
        String email,
        LocalDateTime createdDate,
        AuthProvider authProvider
) {
    public static SignUpResponse from(SiteUser user) {
        return new SignUpResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getCreatedDate(),
                user.getAuthProvider()
        );
    }
}
