package com.jkweilai.demo.config;

import com.jkweilai.demo.config.jwt.JwtTokenProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2AuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtTokenProvider jwtTokenProvider;

    public OAuth2AuthenticationSuccessHandler(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    // 认证成功之后的一个回调方法。
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        // 获取主体（用户信息）
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        // 生成JWT token
        String jwtToken = jwtTokenProvider.generateToken(authentication);

        // 从 OAuth2User对象中获取 username
        String username = getUsernameFromOAuth2User(oAuth2User);

        // 将token返回给前端
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String jsonResponse = String.format("{\"token\": \"%s\", \"username\": \"%s\"}", jwtToken, username);

        response.getWriter().write(jsonResponse);
        response.getWriter().flush();
    }

    private String getUsernameFromOAuth2User(OAuth2User oAuth2User) {
        if (oAuth2User.getAttribute("login") != null) {
            return oAuth2User.getAttribute("login");
        }
        return oAuth2User.getName();
    }
}