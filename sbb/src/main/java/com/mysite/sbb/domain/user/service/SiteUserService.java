package com.mysite.sbb.domain.user.service;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.request.LocalSignInRequest;
import com.mysite.sbb.domain.user.dto.request.LocalSignUpRequest;
import com.mysite.sbb.domain.user.dto.request.PasswordChangeRequest;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.repository.SiteUserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SiteUserService {
    private final SiteUserRepository repository;
    private final PasswordEncoder pwdEncoder;

    @Transactional
    public SiteUser localSignUp(LocalSignUpRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateKeyException(
                    UserConstraint.EMAIL_DUPLICATE_ERROR);
        }
        String encryptedPwd = pwdEncoder.encode(request.rawPassword());
        return repository.save(request.toEntity(encryptedPwd));
    }

    public SiteUser localSignIn(LocalSignInRequest request)
            throws AuthenticationException {
        SiteUser user = findByEmail(request.email());
        if (pwdEncoder.matches(request.rawPassword(), user.getPassword())) {
            return user;
        }
        throw new AuthenticationException(UserConstraint.PASSWORD_MATCH_ERROR);
    }

    private SiteUser findByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(() ->
                new EntityNotFoundException(
                        UserConstraint.EMAIL_NOT_FOUND_ERROR));
    }

    @Transactional
    public SiteUser changePassword(PasswordChangeRequest request, Long userId)
            throws AuthenticationException {
        SiteUser user = repository.findById(userId).orElseThrow(() ->
                new EntityNotFoundException(UserConstraint.EMAIL_NOT_FOUND_ERROR));
        if (!pwdEncoder.matches(request.currentPassword(), user.getPassword())) {
            throw new AuthenticationException(UserConstraint.PASSWORD_MATCH_ERROR);
        }
        return repository.save(
                user.updatePassword(
                        pwdEncoder.encode(request.newPassword())));
    }
}
