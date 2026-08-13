package com.mysite.sbb.global.security;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.global.security.signin.SignInCheckInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SecurityConfig implements WebMvcConfigurer {

    @Autowired
    private SignInCheckInterceptor signInCheckInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(signInCheckInterceptor)
                .order(1)
                .addPathPatterns("/api/**")
                .excludePathPatterns(
                        UserConstraint.FULL_SIGN_UP_URL,
                        UserConstraint.FULL_SIGN_IN_URL,
                        UserConstraint.FULL_SIGN_OUT_URL);
    }
}
