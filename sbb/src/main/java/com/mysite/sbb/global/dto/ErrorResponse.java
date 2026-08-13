package com.mysite.sbb.global.dto;

public record ErrorResponse(
        String code,
        String message,
        String detail
) {
}
