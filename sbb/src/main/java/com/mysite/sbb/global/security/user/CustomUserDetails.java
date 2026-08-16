package com.mysite.sbb.global.security.user;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Getter
public class CustomUserDetails implements UserDetails, OAuth2User, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final Long userId;
    private final String email;
    private final String username;
    private final String password;
    private final UserRole role;
    private Map<String, Object> attributes;

    public CustomUserDetails(SiteUser siteUser) {
        this.userId = siteUser.getId();
        this.email = siteUser.getEmail();
        this.username = siteUser.getUsername();
        this.password = siteUser.getPassword();
        this.role = siteUser.getRole();
    }

    public CustomUserDetails(SiteUser siteUser, Map<String, Object> attributes) {
        this.userId = siteUser.getId();
        this.email = siteUser.getEmail();
        this.username = siteUser.getUsername();
        this.password = siteUser.getPassword();
        this.role = siteUser.getRole();
        this.attributes = attributes;
    }

    public CustomUserDetails(Long userId, String email, String username, String password, UserRole role, Map<String, Object> attributes) {
        this.userId = userId;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.attributes = attributes;
    }

    @Override
    @NullMarked
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(
                new SimpleGrantedAuthority(role != null ? role.getRole() : UserRole.ROLE_USER.getRole()));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    @NullMarked
    public String getUsername() {
        return email;
    }

    @Override
    @NullMarked
    public String getName() {
        return username;
    }

    public Long getId() {
        return userId;
    }

    public Long getUserId() {
        return userId;
    }

    public UserRole getRole() {
        return role;
    }
}
