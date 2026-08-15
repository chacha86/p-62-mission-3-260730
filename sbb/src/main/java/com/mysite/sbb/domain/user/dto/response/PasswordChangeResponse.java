package com.mysite.sbb.domain.user.dto.response;

import com.mysite.sbb.domain.user.entity.SiteUser;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record PasswordChangeResponse(
        String message,
        Long id,
        String username,
        String email,
        LocalDateTime modifiedDate
) {
    public static PasswordChangeResponse from(SiteUser user) {
        return PasswordChangeResponse.builder()
                .message("비밀번호 변경이 완료되었습니다.")
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .modifiedDate(user.getModifiedDate())
                .build();
    }
}
