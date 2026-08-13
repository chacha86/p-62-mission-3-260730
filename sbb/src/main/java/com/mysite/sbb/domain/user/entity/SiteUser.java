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

import static com.mysite.sbb.domain.user.constant.UserConstraint.USERNAME_MAX_LENGTH;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class SiteUser extends BaseEntity {
    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = USERNAME_MAX_LENGTH)
    private String username;

    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Convert(converter = BCryptPwdConverter.class)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    private UserRole role;
}
