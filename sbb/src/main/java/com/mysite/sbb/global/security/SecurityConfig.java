package com.mysite.sbb.global.security;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.global.security.oauth.handler.OAuth2SuccessHandler;
import com.mysite.sbb.global.security.oauth.service.CustomOAuth2UserService;
import com.mysite.sbb.global.security.signin.SignInCheckInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig implements WebMvcConfigurer {
    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final SignInCheckInterceptor signInCheckInterceptor;
    private final Environment env;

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
                        UserConstraint.FULL_LOCAL_SIGN_UP_URL,
                        UserConstraint.FULL_LOCAL_SIGN_IN_URL,
                        UserConstraint.FULL_LOCAL_SIGN_OUT_URL);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/css/**", "/images/**", "/js/**",
                                env.getProperty("H2_CONSOLE_PATH") + "/**",
                                UserConstraint.FULL_LOCAL_SIGN_UP_URL + "/**",
                                UserConstraint.FULL_LOCAL_SIGN_IN_URL + "/**").permitAll()
                        .requestMatchers(UserConstraint.USER_ROOT_URL + "/**")
                        .hasRole(UserRole.ROLE_USER.getRole())
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage(UserConstraint.FULL_LOCAL_SIGN_IN_URL)
                        .defaultSuccessUrl("/api/v1/")
                        .permitAll()
                )
                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(customOAuth2UserService)
                        )
                        .successHandler(oAuth2SuccessHandler)
                )
                .logout(logout -> logout
                        .logoutUrl(UserConstraint.FULL_LOCAL_SIGN_OUT_URL)
                        .logoutSuccessUrl("/api/v1/")
                        .permitAll()
                );
        return http.build();
    }
}
