package com.mysite.sbb.global.security.password.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static com.mysite.sbb.domain.user.constant.UserConstraint.PASSWORD_BLANK_ERROR;

@Converter
public class BCryptPwdConverter implements AttributeConverter<String, String> {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String convertToDatabaseColumn(String rawPwd) {
        if (rawPwd == null)
            throw new IllegalArgumentException(PASSWORD_BLANK_ERROR);
        return encoder.encode(rawPwd);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        return dbData;
    }
}
