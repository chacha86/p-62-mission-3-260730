package com.mysite.sbb.global.security.user;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Getter
public class CustomUserDetails implements UserDetails, OAuth2User {
    private final SiteUser siteUser;
    private Map<String, Object> attributes;

    public CustomUserDetails(SiteUser siteUser) {
        this.siteUser = siteUser;
    }

    public CustomUserDetails(SiteUser siteUser, Map<String, Object> attributes) {
        this.siteUser = siteUser;
        this.attributes = attributes;
    }

    @Override
    @NullMarked
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(
                new SimpleGrantedAuthority(siteUser.getRole().getRole()));
    }

    @Override
    public String getPassword() {
        return siteUser.getPassword();
    }

    @Override
    @NullMarked
    public String getUsername() {
        return siteUser.getEmail();
    }

    @Override
    @NullMarked
    public String getName() {
        return siteUser.getUsername();
    }

    public Long getUserId() {
        return siteUser.getId();
    }

    public UserRole getRole() {
        return siteUser.getRole();
    }
}
