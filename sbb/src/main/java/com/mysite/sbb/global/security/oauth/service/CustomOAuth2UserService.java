package com.mysite.sbb.global.security.oauth.service;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.repository.SiteUserRepository;
import com.mysite.sbb.global.security.oauth.attribute.OAuthAttributes;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomOAuth2UserService
        implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {
    private final SiteUserRepository repository;

    @Override
    public OAuth2User loadUser(@NonNull OAuth2UserRequest userRequest)
            throws OAuth2AuthenticationException {

        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate =
                new DefaultOAuth2UserService();

        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        String registrationId =
                userRequest.getClientRegistration().getRegistrationId();

        String userNameAttributeName =
                userRequest.getClientRegistration().getProviderDetails()
                        .getUserInfoEndpoint().getUserNameAttributeName();

        OAuthAttributes attributes = OAuthAttributes.of(
                registrationId, userNameAttributeName, oAuth2User.getAttributes());

        SiteUser user = saveOrUpdate(attributes);
        return new CustomUserDetails(user, attributes.getAttributes());
    }

    private SiteUser saveOrUpdate(OAuthAttributes attributes) {
        SiteUser user = repository.findByEmail(attributes.getEmail())
                .map(entity -> entity.updateUsername(attributes.getName()))
                .orElse(attributes.toEntity());

        return repository.save(user);
    }
}
