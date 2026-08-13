package com.mysite.sbb.domain.user.controller;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.*;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.domain.user.service.SiteUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(UserConstraint.USER_ROOT_URL)
public class SiteUserController {
    private final SiteUserService service;

    @GetMapping(UserConstraint.SIGN_UP_URL)
    public String signupForm() {
        return UserConstraint.FULL_SIGN_UP_URL;
    }

    @PostMapping(UserConstraint.SIGN_UP_URL)
    public ResponseEntity<SignUpResponse> signup(@Valid SignUpRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SignUpResponse.from(service.signup(request)));
    }

    @GetMapping(UserConstraint.SIGN_IN_URL)
    public String signInForm() {
        return UserConstraint.FULL_SIGN_IN_URL;
    }

    @PostMapping(UserConstraint.SIGN_IN_URL)
    public ResponseEntity<String> signIn(@Valid SignInRequest signinRequest,
                                                 HttpServletRequest httpRequest) {
        SiteUser user = service.signin(signinRequest);
        HttpSession session = httpRequest.getSession();
        session.setAttribute(UserRole.ROLE_USER.getRole(), new SessionUser(user));
        return ResponseEntity.ok(UserConstraint.USER_SIGNIN_COMPLETE);
    }

    @PostMapping(UserConstraint.SIGN_OUT_URL)
    public ResponseEntity<String> signOut(HttpServletRequest httpRequest) {
        HttpSession session = httpRequest.getSession(false);
        if (session != null) session.invalidate();
        return ResponseEntity.ok(UserConstraint.USER_SIGNOUT_COMPLETE);
    }
}
