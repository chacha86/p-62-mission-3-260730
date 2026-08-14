package com.mysite.sbb.global;

import com.mysite.sbb.global.security.admin.Admin;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InitData implements CommandLineRunner {
    private final Admin admin;
    private final Environment env;

    @Override
    public void run(String... args) throws Exception {
        admin.createAdminIfNotExists(
                env.getProperty("ADMIN_EMAIL"),
                env.getProperty("ADMIN_NAME"),
                env.getProperty("ADMIN_PWD")
        );
    }
}
