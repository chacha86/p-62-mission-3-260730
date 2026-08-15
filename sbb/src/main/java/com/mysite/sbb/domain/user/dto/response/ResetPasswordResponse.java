package com.mysite.sbb.domain.user.dto.response;

import com.mysite.sbb.domain.user.entity.SiteUser;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record ResetPasswordResponse(
        String message,
        Long userId,
        String email,
        String username,
        LocalDateTime modifiedDate
) {
    public static ResetPasswordResponse from(SiteUser user) {
        return ResetPasswordResponse.builder()
                .message("비밀번호 초기화 및 변경 작업이 완료되었습니다.")
                .userId(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .modifiedDate(user.getModifiedDate())
                .build();
    }
}
