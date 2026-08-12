package com.mysite.sbb.domain.user.controller;

import com.mysite.sbb.domain.user.dto.CreateUserRequest;
import com.mysite.sbb.domain.user.dto.CreateUserResponse;
import com.mysite.sbb.domain.user.dto.SessionUser;
import com.mysite.sbb.domain.user.dto.UserRole;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private static final String USER_RESOURCE_PATH = "/{id}";
    private final UserService userService;

    @PostMapping
    public ResponseEntity<CreateUserResponse> signup(@Valid CreateUserRequest request) {
        SiteUser user = userService.create(request);
        URI location = buildCreatedUserUri(user);
        CreateUserResponse response = CreateUserResponse.from(user);
        return ResponseEntity.created(location).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid CreateUserRequest userRequest,
                                        HttpServletRequest httpRequest) {
        SiteUser user = userService.authenticate(
                userRequest.email(), userRequest.password1());
        HttpSession session = httpRequest.getSession();
        session.setAttribute(UserRole.USER.getValue(), new SessionUser(user));
        return ResponseEntity.ok("로그인에 성공했습니다.");
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest httpRequest) {
        HttpSession session = httpRequest.getSession(false);
        if (session != null) session.invalidate();
        return ResponseEntity.ok("로그아웃에 성공했습니다.");
    }

    private URI buildCreatedUserUri(SiteUser user) {
        return ServletUriComponentsBuilder.fromCurrentRequest()
                .path(USER_RESOURCE_PATH)
                .buildAndExpand(user.getId())
                .toUri();
    }
}
