package com.mysite.sbb.domain.user.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mysite.sbb.global.entity.BaseEntity;
import com.mysite.sbb.global.security.password.converter.BCryptPwdConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class SiteUser extends BaseEntity {
    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Convert(converter = BCryptPwdConverter.class)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private UserRole role;

    public static SiteUser of(String email, String username, String password) {
        return new SiteUser(email, username, password, UserRole.ROLE_USER);
    }

    protected static SiteUser of(String email, String username, String password, UserRole role) {
        return new SiteUser(email, username, password, role);
    }
}
