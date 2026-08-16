package com.mysite.sbb.domain.user.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;
import lombok.Getter;

import java.io.Serializable;

@Getter
public class SessionUser implements Serializable {
    private final Long id;
    private final String email;
    private final String username;

    public SessionUser(SiteUser user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.username = user.getUsername();
    }

    public SessionUser(Long id, String email, String username) {
        this.id = id;
        this.email = email;
        this.username = username;
    }
}
