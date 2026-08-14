package com.mysite.sbb.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRole {
    ROLE_ADMIN("ROLE_ADMIN"),
    ROLE_USER("ROLE_USER");

    final String role;

    public boolean isAdmin() {
        return this.equals(ROLE_ADMIN);
    }
}
