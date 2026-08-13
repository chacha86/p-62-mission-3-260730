package com.mysite.sbb.domain.user.dto;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SignInRequest(
        @NotBlank(message = UserConstraint.EMAIL_BLANK_ERROR)
        @Email(message = UserConstraint.EMAIL_FORMAT_ERROR)
        String email,

        @NotBlank(message = UserConstraint.PASSWORD_BLANK_ERROR)
        String password
) {
}
