package com.mysite.sbb.global.security.admin;

import com.mysite.sbb.domain.user.dto.request.LocalSignUpRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class AdminInitData {

    @Bean
    CommandLineRunner initAdmin(Admin admin, Environment env) {
        return _ -> admin.createAdminIfNotExists(LocalSignUpRequest.builder()
                .email(env.getProperty("ADMIN_EMAIL"))
                .username(env.getProperty("ADMIN_NAME"))
                .rawPassword(env.getProperty("ADMIN_PWD"))
                .build());
    }
}
