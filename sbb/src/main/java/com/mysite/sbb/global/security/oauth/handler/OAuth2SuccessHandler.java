package com.mysite.sbb.global.security.oauth.handler;

import com.mysite.sbb.domain.user.constant.UserConstraint;
import com.mysite.sbb.domain.user.dto.SessionUser;
import com.mysite.sbb.domain.user.entity.UserRole;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        @NonNull HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        HttpSession session = request.getSession();
        session.setAttribute(
                UserRole.ROLE_USER.getRole(),
                new SessionUser(user.getUserId(), user.getUsername(), user.getName())
        );

        getRedirectStrategy().sendRedirect(request, response, UserConstraint.FRONTEND_REDIRECT_URL);
    }
}
