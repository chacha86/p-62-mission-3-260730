package com.mysite.sbb.domain.user.service;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.SignInRequest;
import com.mysite.sbb.domain.user.dto.SignUpRequest;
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
    public SiteUser signUp(SignUpRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateKeyException(
                    UserConstraint.EMAIL_DUPLICATE_ERROR);
        }
        return repository.save(request.toEntity());
    }

    public SiteUser signIn(SignInRequest request) throws AuthenticationException {
        SiteUser user = findByEmail(request.email());
        if (pwdEncoder.matches(request.password(), user.getPassword())) {
            return user;
        }
        throw new AuthenticationException(UserConstraint.PASSWORD_MATCH_ERROR);
    }

    private SiteUser findByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(() ->
                new EntityNotFoundException(
                        UserConstraint.EMAIL_NOT_FOUND_ERROR));
    }
}
