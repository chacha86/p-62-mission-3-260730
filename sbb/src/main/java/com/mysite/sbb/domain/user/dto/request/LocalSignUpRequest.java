package com.mysite.sbb.domain.user.dto.request;

import com.mysite.sbb.domain.user.entity.AuthProvider;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.global.security.password.annotation.PasswordMatch;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import static com.mysite.sbb.domain.user.constant.UserConstraint.*;

@Builder
@PasswordMatch
public record LocalSignUpRequest(
        @NotBlank(message = USERNAME_BLANK_ERROR)
        @Size(min = USERNAME_MIN_LENGTH, max = USERNAME_MAX_LENGTH,
                message = USERNAME_LENGTH_ERROR)
        String username,

        @NotBlank(message = PASSWORD_BLANK_ERROR)
        @Size(min = PASSWORD_MIN_LENGTH, max = PASSWORD_MAX_LENGTH,
                message = PASSWORD_LENGTH_ERROR)
        String rawPassword,

        @NotBlank(message = PASSWORD_BLANK_ERROR)
        @Size(min = PASSWORD_MIN_LENGTH, max = PASSWORD_MAX_LENGTH,
                message = PASSWORD_LENGTH_ERROR)
        String confirmPassword,

        @NotBlank(message = EMAIL_BLANK_ERROR)
        @Email(message = EMAIL_FORMAT_ERROR)
        String email
) {
    public SiteUser toEntity(String encryptedPwd) {
        return SiteUser.builder()
                .username(username)
                .password(encryptedPwd)
                .email(email)
                .role(UserRole.ROLE_USER)
                .authProvider(AuthProvider.LOCAL)
                .build();
    }
}
