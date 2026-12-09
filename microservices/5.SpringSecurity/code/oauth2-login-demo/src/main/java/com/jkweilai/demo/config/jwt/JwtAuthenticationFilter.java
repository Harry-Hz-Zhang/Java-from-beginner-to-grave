package com.jkweilai.demo.config.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

// OncePerRequestFilter 的核心作用是：在一个请求的完整生命周期中，不管它经过了多少次内部跳转，这个过滤器都只执行一次。
// 他是springmvc中提供的，不是security中提供的。
// 为什么要继承 OncePerRequestFilter ，原因是在同一次请求当中JWT的认证只需要认证一次。
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;

    // 构造函数注入JWT令牌提供者用于后续的令牌验证和解析
    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    // 拦截每个HTTP请求
    // 1.验证JWT是否有效
    // 2.从JWT中解析信息，将信息存储到安全上下文中。
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 从请求对象中获取Token（获取到JWT）
        String token = getTokenFromRequest(request);

        if (token != null && jwtTokenProvider.validateToken(token)) {
            // 从JWT中解析用户名
            String username = jwtTokenProvider.getUsernameFromToken(token);
            // 从JWT中解析角色列表
            List<String> roles = jwtTokenProvider.getRolesFromToken(token);
            // 将 List<String> 转换成 List<SimpleGrantedAuthority>
            List<SimpleGrantedAuthority> authorities = roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
            // 创建 UsernamePasswordAuthenticationToken
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, authorities);
            // 将认证信息存放到安全上下文中
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }

    // 从请求的Authorization头部提取Bearer令牌字符串。
    private String getTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}