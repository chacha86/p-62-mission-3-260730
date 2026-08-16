package com.mysite.sbb.domain.user.dto.response;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import lombok.AccessLevel;
import lombok.Builder;

@Builder(access = AccessLevel.PRIVATE)
public record UserProfileResponse(
        Long id,
        String username,
        String email
) {
    public static UserProfileResponse from(SiteUser siteUser) {
        return UserProfileResponse.builder()
                .id(siteUser.getId())
                .username(siteUser.getUsername())
                .email(siteUser.getEmail())
                .build();
    }

    public static UserProfileResponse from(CustomUserDetails user) {
        return UserProfileResponse.builder()
                .id(user.getUserId())
                .username(user.getName())
                .email(user.getUsername())
                .build();
    }

    public static UserProfileResponse of(Long id, String username, String email) {
        return UserProfileResponse.builder()
                .id(id)
                .username(username)
                .email(email)
                .build();
    }
}
