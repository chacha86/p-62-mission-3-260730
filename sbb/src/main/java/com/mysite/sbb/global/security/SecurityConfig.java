package com.mysite.sbb.global.security;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.global.security.signin.SignInCheckInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebSecurity
public class SecurityConfig implements WebMvcConfigurer {

    @Autowired
    private SignInCheckInterceptor signInCheckInterceptor;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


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

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        UserConstraint.FULL_SIGN_UP_URL,
                        UserConstraint.FULL_SIGN_IN_URL).permitAll()
                .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage(UserConstraint.FULL_SIGN_IN_URL)
                        .defaultSuccessUrl("/api/v1/")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl(UserConstraint.FULL_SIGN_OUT_URL)
                        .logoutSuccessUrl("/api/v1/")
                        .permitAll()
                );
        return http.build();
    }
}
