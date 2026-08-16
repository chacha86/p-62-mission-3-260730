package com.mysite.sbb.domain.user.dto.request;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VerifyMailCodeRequest(
        @NotBlank(message = UserConstraint.EMAIL_BLANK_ERROR)
        @Email(message = UserConstraint.EMAIL_FORMAT_ERROR)
        String email,

        @NotBlank(message = "인증번호를 입력해주세요.")
        @Size(min = 6, max = 6, message = "인증번호는 6자리입니다.")
        String verifyCode
) {}
