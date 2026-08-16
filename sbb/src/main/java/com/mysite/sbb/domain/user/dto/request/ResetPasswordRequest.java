package com.mysite.sbb.domain.user.dto.request;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.global.security.password.annotation.PasswordMatch;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@PasswordMatch
public record ResetPasswordRequest(

        @NotBlank(message = UserConstraint.EMAIL_BLANK_ERROR)
        @Email(message = UserConstraint.EMAIL_FORMAT_ERROR)
        String email,

        @NotBlank(message = UserConstraint.PASSWORD_BLANK_ERROR)
        @Size(min = UserConstraint.PASSWORD_MIN_LENGTH,
                max = UserConstraint.PASSWORD_MAX_LENGTH,
                message = UserConstraint.PASSWORD_LENGTH_ERROR)
        String newPassword,

        @NotBlank(message = UserConstraint.PASSWORD_BLANK_ERROR)
        @Size(min = UserConstraint.PASSWORD_MIN_LENGTH,
                max = UserConstraint.PASSWORD_MAX_LENGTH,
                message = UserConstraint.PASSWORD_LENGTH_ERROR)
        String newPasswordConfirm,

        @NotBlank(message = "올바르지 못한 토큰이거나 만료된 토큰입니다.")
        String resetToken
) {
}
