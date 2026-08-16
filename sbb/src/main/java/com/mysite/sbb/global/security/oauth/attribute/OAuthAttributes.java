package com.mysite.sbb.global.security.oauth.attribute;

import com.mysite.sbb.domain.user.entity.AuthProvider;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
public class OAuthAttributes {
    private final Map<String, Object> attributes;
    private final String nameAttributeKey;
    private final String name;
    private final String email;
    private final AuthProvider authProvider;
    private final String providerId;

    @Builder
    public OAuthAttributes(Map<String, Object> attributes,
                           String nameAttributeKey,
                           String name, String email,
                           AuthProvider authProvider,
                           String providerId) {
        this.attributes = attributes;
        this.nameAttributeKey = nameAttributeKey;
        this.name = name;
        this.email = email;
        this.authProvider = authProvider;
        this.providerId = providerId;
    }

    public static OAuthAttributes of(String registrationId,
                                     String userNameAttributeName,
                                     Map<String, Object> attributes) {
        return switch(AuthProvider.valueOf(registrationId.toUpperCase())) {
            case GOOGLE -> ofGoogle(userNameAttributeName, attributes);
            default -> throw new IllegalArgumentException(
                    "올바르지 않은 등록ID : " + registrationId);
        };
    }

    private static OAuthAttributes ofGoogle(String userNameAttributeName,
                                            Map<String, Object> attributes) {
        return OAuthAttributes.builder()
                .name((String) attributes.get("name"))
                .email((String) attributes.get("email"))
                .attributes(attributes)
                .nameAttributeKey(userNameAttributeName)
                .authProvider(AuthProvider.GOOGLE)
                .providerId((String) attributes.get("sub"))
                .build();
    }

    public SiteUser toEntity() {
        return SiteUser.builder()
                .username(name)
                .email(email)
                .role(UserRole.ROLE_USER)
                .authProvider(authProvider)
                .providerId(providerId)
                .build();
    }
}
