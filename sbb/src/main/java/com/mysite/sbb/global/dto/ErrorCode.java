package com.mysite.sbb.global.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    INVALID_INPUT(HttpStatus.BAD_REQUEST,
            "INVALID_INPUT",
            "잘못된 입력 값입니다."),
    METHOD_ARGUMENT_TYPE_MISMATCH(HttpStatus.BAD_REQUEST,
            "METHOD_ARGUMENT_TYPE_MISMATCH",
            "잘못된 타입의 인수입니다."),

    UNAUTHORIZED(HttpStatus.UNAUTHORIZED,
            "UNAUTHORIZED",
            "인증되지 않은 사용자입니다."),

    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND,
            "RESOURCE_NOT_FOUND",
            "리소스를 찾을 수 없습니다."),

    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED,
            "METHOD_NOT_ALLOWED",
            "허용되지 않은 HTTP 메서드입니다."),

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR,
            "INTERNAL_SERVER_ERROR",
            "서버 오류가 발생했습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
