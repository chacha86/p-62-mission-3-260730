package com.mysite.sbb.domain.user.dto.response;

import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record VerifyMailCodeResponse(
        String resetToken,
        LocalDateTime responsedAt
) {
    public static VerifyMailCodeResponse from(String resetToken) {
        return VerifyMailCodeResponse.builder()
                .resetToken(resetToken)
                .responsedAt(LocalDateTime.now())
                .build();
    }
}
