package com.mysite.sbb.domain.user.controller;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.SessionUser;
import com.mysite.sbb.domain.user.dto.SignInRequest;
import com.mysite.sbb.domain.user.dto.SignUpRequest;
import com.mysite.sbb.domain.user.dto.SignUpResponse;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.domain.user.service.SiteUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(UserConstraint.USER_ROOT_URL)
public class SiteUserController {
    private final SiteUserService service;

    @GetMapping(UserConstraint.SIGN_UP_URL)
    public String signupForm() {
        return UserConstraint.FULL_SIGN_UP_URL;
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping(UserConstraint.SIGN_UP_URL)
    public ResponseEntity<SignUpResponse> signup(
            @Valid @RequestBody SignUpRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SignUpResponse.from(service.signUp(request)));
    }

    @GetMapping(UserConstraint.SIGN_IN_URL)
    public String signInForm() {
        return UserConstraint.FULL_SIGN_IN_URL;
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping(UserConstraint.SIGN_IN_URL)
    public ResponseEntity<String> signIn (
            @Valid @RequestBody SignInRequest signinRequest,
            HttpServletRequest httpRequest) throws AuthenticationException {
        SiteUser user = service.signIn(signinRequest);
        HttpSession session = httpRequest.getSession();
        session.setAttribute(UserRole.ROLE_USER.getRole(), new SessionUser(user));
        return ResponseEntity.ok(UserConstraint.USER_SIGNIN_COMPLETE);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(UserConstraint.SIGN_OUT_URL)
    public ResponseEntity<String> signOut(HttpServletRequest httpRequest) {
        HttpSession session = httpRequest.getSession(false);
        if (session != null) session.invalidate();
        return ResponseEntity.ok(UserConstraint.USER_SIGNOUT_COMPLETE);
    }
}
