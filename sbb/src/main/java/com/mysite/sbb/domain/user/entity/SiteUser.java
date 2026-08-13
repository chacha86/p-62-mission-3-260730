package com.mysite.sbb.domain.user.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mysite.sbb.global.entity.BaseEntity;
import com.mysite.sbb.global.security.password.converter.BCryptPwdConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static com.mysite.sbb.domain.user.constant.UserConstraint.USERNAME_MAX_LENGTH;

@Getter
@Entity
@NoArgsConstructor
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

    private final UserRole role = UserRole.ROLE_USER;
}
