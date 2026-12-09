package com.jkweilai.demo.config;

import com.jkweilai.demo.config.jwt.JwtAuthenticationFilter;
import com.jkweilai.demo.config.jwt.JwtTokenProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    // JWT工具类
    private final JwtTokenProvider jwtTokenProvider;

    // 采用构造注入。
    public WebSecurityConfig(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    // 定义HTTP安全过滤链的主配置方法。
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF防护因为使用无状态的JWT认证。
                .csrf(csrf -> csrf.disable())
                // 设置会话管理为无状态，不创建服务器端Session。（不再使用 HttpSession机制）
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 配置请求授权规则。
                .authorizeHttpRequests(authz -> authz
                        // 允许这些路径无需认证即可访问。实际上当引入oauth2的client依赖后，/login/** 和 /oauth2/** 会被默认放行。
                        .requestMatchers("/", "/login", "/oauth2/**", "/auth/**", "/api/public")
                        .permitAll()
                        .requestMatchers("/api/protected")
                        .hasRole("USER")
                        .anyRequest()
                        .authenticated() // 其他所有请求都需要认证后才能访问。
                )
                //  配置OAuth2登录功能。
                .oauth2Login(oauth2 -> oauth2
                        // 设置OAuth2登录成功后的自定义处理器。
                        .successHandler(oauth2AuthenticationSuccessHandler()))
                //在OAuth2登录过滤器前添加JWT认证过滤器。
                // 如果请求已经携带有效 JWT 时，直接认证通过，不再走 OAuth2 登录流程
                // 将认证过滤器放到登录过滤器之前。如果JWT认证通过了，就没必要走登录过滤器了。
                .addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider), org.springframework.security.oauth2.client.web.OAuth2LoginAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public OAuth2AuthenticationSuccessHandler oauth2AuthenticationSuccessHandler() {
        return new OAuth2AuthenticationSuccessHandler(jwtTokenProvider);
    }
}