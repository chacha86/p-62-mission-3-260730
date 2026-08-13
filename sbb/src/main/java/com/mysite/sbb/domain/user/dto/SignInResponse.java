package com.mysite.sbb.domain.user.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;

public record SignInResponse(
        String username,
        String email,
        UserRole role
) {
    public static SignInResponse from(SiteUser user) {
        return new SignInResponse(
                user.getUsername(),
                user.getEmail(),
                user.getRole());
    }
}
