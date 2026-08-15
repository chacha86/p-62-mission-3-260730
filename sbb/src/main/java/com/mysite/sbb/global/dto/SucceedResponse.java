package com.mysite.sbb.global.dto;

import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record SucceedResponse(
        LocalDateTime responsedAt,
        String message
) {
    public static SucceedResponse from(String message) {
        return SucceedResponse.builder()
                .responsedAt(LocalDateTime.now())
                .message(message)
                .build();
    }
}
