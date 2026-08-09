package com.mysite.sbb;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class SbbRunner implements ApplicationRunner {
    @Override
    public void run(@NonNull ApplicationArguments args) {
        init();
    }

    void init() {
        System.out.println("초기화 완료.");
    }
}
