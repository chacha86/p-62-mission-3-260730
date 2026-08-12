package com.mysite.sbb.domain.user.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;

import java.time.LocalDateTime;

public record CreateUserResponse(
        Long id,
        String email,
        String username,
        LocalDateTime createdDate
) {
    public static CreateUserResponse from(SiteUser user) {
        return new CreateUserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getCreateDate()
        );
    }
}
