package com.mysite.sbb.domain.user.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;

import java.time.LocalDateTime;

public record SignUpResponse(
        Long id,
        String username,
        String email,
        LocalDateTime createdDate
) {
    public static SignUpResponse from(SiteUser user) {
        return new SignUpResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getCreatedDate()
        );
    }
}
