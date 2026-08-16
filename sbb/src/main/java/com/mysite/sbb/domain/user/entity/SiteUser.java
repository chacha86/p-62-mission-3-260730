package com.mysite.sbb.domain.user.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.global.entity.BaseEntity;
import com.mysite.sbb.global.security.password.converter.BCryptPwdConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SiteUser extends BaseEntity {
    @Email
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "username", nullable = false)
    private String username;

    @Column(name = "rawPassword")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Convert(converter = BCryptPwdConverter.class)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    private AuthProvider authProvider;

    private String providerId;

    @Builder
    public SiteUser(
            String email,
            String username,
            String password,
            UserRole role,
            AuthProvider authProvider,
            String providerId
    ) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.authProvider = authProvider;
        this.providerId = providerId;
    }

    public SiteUser updateUsername(String username) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException(
                    UserConstraint.USERNAME_BLANK_ERROR);
        }
        this.username = username;
        return this;
    }

    public SiteUser updatePassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException(
                    UserConstraint.PASSWORD_BLANK_ERROR);
        }
        this.password = password;
        return this;
    }
}
