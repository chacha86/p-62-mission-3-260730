package com.mysite.sbb.global.dto;

import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.validation.constraints.NotNull;

public record RequestUserInfo(
        @NotNull(message = "사용자 id는 필수 입력값입니다.")
        Long id,

        @NotNull(message = "사용자 role은 필수 입력값입니다.")
        UserRole role
) {
    public static RequestUserInfo from(CustomUserDetails user) {
        return new RequestUserInfo(user.getUserId(), user.getRole());
    }
}
