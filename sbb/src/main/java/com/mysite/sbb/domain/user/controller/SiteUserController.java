package com.mysite.sbb.domain.user.controller;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.request.*;
import com.mysite.sbb.domain.user.dto.response.*;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.service.PasswordResetService;
import com.mysite.sbb.domain.user.service.SiteUserService;
import com.mysite.sbb.global.dto.SucceedResponse;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(UserConstraint.USER_ROOT_URL)
public class SiteUserController {
    private final SiteUserService siteUserService;
    private final PasswordResetService passwordResetService;

    @GetMapping(UserConstraint.SIGN_UP_URL)
    public String signupForm() {
        return UserConstraint.FULL_LOCAL_SIGN_UP_URL;
    }

    @GetMapping(UserConstraint.SIGN_IN_URL)
    public String signInForm() {
        return UserConstraint.FULL_LOCAL_SIGN_IN_URL;
    }

    @GetMapping(UserConstraint.PROFILE_URL)
    public String profileForm(Model model,
                              @AuthenticationPrincipal CustomUserDetails user) {
        model.addAttribute("username", user.getName());
        model.addAttribute("email", user.getUsername());
        return UserConstraint.FULL_LOCAL_PROFILE_URL;
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping(UserConstraint.USER_AUTH_URL)
    public ResponseEntity<UserProfileResponse> getCurrentUser(
            @AuthenticationPrincipal CustomUserDetails user) {
        SiteUser siteUser = user.getSiteUser();
        UserProfileResponse response = UserProfileResponse.from(siteUser);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping(UserConstraint.SIGN_UP_URL)
    public ResponseEntity<SignUpResponse> localSignUp(
            @Valid @RequestBody LocalSignUpRequest request) {
        SiteUser siteUser = siteUserService.localSignUp(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(SignUpResponse.from(siteUser));
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping(UserConstraint.SIGN_IN_URL)
    public ResponseEntity<SucceedResponse> localSignIn(
            @Valid @RequestBody LocalSignInRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) throws AuthenticationException {
        SiteUser user = siteUserService.localSignIn(request);

        CustomUserDetails userDetails = new CustomUserDetails(user);
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
        SecurityContextHolder.getContext().setAuthentication(authToken);

        HttpSessionSecurityContextRepository
                securityContextRepository =
                new HttpSessionSecurityContextRepository();

        securityContextRepository.saveContext(
                SecurityContextHolder.getContext(),
                httpRequest,
                httpResponse
        );

        return ResponseEntity.ok(SucceedResponse.from("로그인 되었습니다."));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(UserConstraint.PASSWORD_CHANGE_URL)
    public ResponseEntity<PasswordChangeResponse> changePassword(
            @Valid @RequestBody PasswordChangeRequest request,
            @AuthenticationPrincipal CustomUserDetails user)
            throws AuthenticationException {
        SiteUser updatedUser = siteUserService.changePassword(request, user.getSiteUser());
        return ResponseEntity.ok(PasswordChangeResponse.from(updatedUser));
    }

    @PreAuthorize("isAnonymous()")
    @GetMapping(UserConstraint.PASSWORD_RESET_URL)
    public ResponseEntity<SucceedResponse> sendVerificationCode(
            @Valid @RequestBody SendVerificationCodeRequest request) {
        passwordResetService.sendVerificationCode(request.email());
        return ResponseEntity.ok(
                SucceedResponse.from("인증 코드가 전송되었습니다."));
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping(UserConstraint.PASSWORD_RESET_URL)
    public ResponseEntity<VerifyMailCodeResponse> verifyCode(
            @Valid @RequestBody VerifyMailCodeRequest request) {
        String resetToken = passwordResetService.verifyCode(request);
        return ResponseEntity.ok(VerifyMailCodeResponse.from(resetToken));
    }

    @PreAuthorize("isAnonymous()")
    @PatchMapping(UserConstraint.PASSWORD_RESET_URL)
    public ResponseEntity<ResetPasswordResponse> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request) {
        SiteUser user = passwordResetService.resetPassword(request);
        return ResponseEntity.ok(ResetPasswordResponse.from(user));
    }
}
