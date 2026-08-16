package com.mysite.sbb.global.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;

public record AuthorInfo(
        Long id,
        String username
) {
    public static AuthorInfo from(SiteUser user) {
        return new AuthorInfo(user.getId(), user.getUsername());
    }
}
