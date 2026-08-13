package com.mysite.sbb.global.security.password.validator;

import com.mysite.sbb.domain.user.dto.SignUpRequest;
import com.mysite.sbb.global.security.password.annotation.PasswordMatch;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, Object> {
    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value instanceof SignUpRequest request) {
            String pwd = request.password();
            String confirmPwd = request.confirmPassword();
            return pwd.equals(confirmPwd);
        }
        return true;
    }
}
