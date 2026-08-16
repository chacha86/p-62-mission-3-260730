package com.mysite.sbb.global.security.password.validator;

import com.mysite.sbb.domain.user.dto.request.LocalSignUpRequest;
import com.mysite.sbb.domain.user.dto.request.PasswordChangeRequest;
import com.mysite.sbb.domain.user.dto.request.ResetPasswordRequest;
import com.mysite.sbb.global.security.password.annotation.PasswordMatch;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, Object> {
    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value instanceof LocalSignUpRequest request) {
            String pwd = request.rawPassword();
            String confirmPwd = request.confirmPassword();
            return pwd.equals(confirmPwd);
        }
        if (value instanceof PasswordChangeRequest request) {
            String pwd = request.newPassword();
            String confirmPwd = request.newPasswordConfirm();
            return pwd.equals(confirmPwd);
        }
        if (value instanceof ResetPasswordRequest request) {
            String pwd = request.newPassword();
            String confirmPwd = request.newPasswordConfirm();
            return pwd.equals(confirmPwd);
        }
        return true;
    }
}
