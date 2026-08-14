package com.mysite.sbb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@Profile("dev")
public class SbbApplication {
    static void main(String[] args) {
        SpringApplication.run(SbbApplication.class, args);
    }
}
