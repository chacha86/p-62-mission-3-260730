package com.mysite.sbb.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRole {
    ROLE_ADMIN("ADMIN"),
    ROLE_USER("USER");

    final String role;
}
