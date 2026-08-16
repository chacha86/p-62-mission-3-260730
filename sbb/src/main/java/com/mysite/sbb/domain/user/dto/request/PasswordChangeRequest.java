package com.mysite.sbb.domain.user.dto.request;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.global.security.password.annotation.PasswordMatch;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@PasswordMatch
public record PasswordChangeRequest(
        @NotBlank(message = "기존 비밀번호를 입력해주세요.")
        @Size(min = UserConstraint.PASSWORD_MIN_LENGTH,
                max = UserConstraint.PASSWORD_MAX_LENGTH,
                message = UserConstraint.PASSWORD_LENGTH_ERROR)
        String currentPassword,

        @NotBlank(message = "새 비밀번호를 입력해주세요.")
        @Size(min = UserConstraint.PASSWORD_MIN_LENGTH,
                max = UserConstraint.PASSWORD_MAX_LENGTH,
                message = UserConstraint.PASSWORD_LENGTH_ERROR)
        String newPassword,

        @NotBlank(message = "새 비밀번호를 다시 입력해주세요.")
        @Size(min = UserConstraint.PASSWORD_MIN_LENGTH,
                max = UserConstraint.PASSWORD_MAX_LENGTH,
                message = UserConstraint.PASSWORD_LENGTH_ERROR)
        String newPasswordConfirm
) {}
