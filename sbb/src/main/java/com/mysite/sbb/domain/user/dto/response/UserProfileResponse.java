package com.mysite.sbb.domain.user.dto.response;

import com.mysite.sbb.domain.user.entity.SiteUser;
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
}
