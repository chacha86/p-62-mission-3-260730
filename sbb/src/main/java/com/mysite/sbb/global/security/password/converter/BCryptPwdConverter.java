package com.mysite.sbb.global.security.password.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Converter
public class BCryptPwdConverter implements AttributeConverter<String, String> {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String convertToDatabaseColumn(String rawPwd) {
        if (rawPwd == null) return null;
        return encoder.encode(rawPwd);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        return dbData;
    }
}
