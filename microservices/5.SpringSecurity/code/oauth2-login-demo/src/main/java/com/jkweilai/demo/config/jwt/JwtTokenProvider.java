package com.jkweilai.demo.config.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

// 这是一个工具类，为了方便操作JWT而存在。
@Component
public class JwtTokenProvider {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration}")
    private long jwtExpiration;

    @Value("${app.jwt.issuer}")
    private String jwtIssuer;

    /**
     * 1.这个方法的作用是：将 secret 字符串包装成 SecretKey对象。
     * 2.为什么要包装？因为在生成JWT签名的时候，那个方法中需要的参数类型是：SecretKey 类型。
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /**
     * 从JWT令牌中解析并提取用户名主题(subject)。
     */
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }

    /**
     * 验证JWT令牌的签名有效性和格式正确性。
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * 从JWT令牌中提取用户角色权限列表。
     */
    public List<String> getRolesFromToken(String token) {
        Claims claims = Jwts.parser().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();

        return claims.get("roles", List.class);
    }

    /**
     * 使用用户认证信息生成包含用户名、角色和过期时间的JWT令牌。
     */
    public String generateToken(Authentication authentication) {
        // 从认证信息中取出用户名
        String username = authentication.getName();

        // 从认证信息当中获取当前用户关联的角色/权限（返回一个角色/权限的List集合）
        List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());

        // 每个角色名前添加 ROLE_ 前缀。
        List<String> normalizedRoles = normalizeRoles(roles);

        // 系统当前时间
        Date now = new Date();
        // 过期时间
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                .setSubject(username)           // 设置JWT主题，存储用户名作为用户唯一标识
                .setIssuer(jwtIssuer)            // 设置JWT签发者，标识token来自哪个应用
                .setIssuedAt(now)                // 设置JWT签发时间，用于计算token年龄
                .setExpiration(expiryDate)       // 设置JWT过期时间，到达此时间后token失效
                .claim("roles", normalizedRoles) // 添加自定义声明，存储用户标准化后的角色列表
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // 使用 HS256算法和密钥 对JWT进行签名，防止篡改
                .compact();                       // 将以上所有设置组装成最终的JWT字符串
    }

    /**
     * 标准化角色列表，确保包含 ROLE_USER 并正确处理各种角色格式
     * @PreAuthorize("hasRole('ADMIN')")  在检查的时候会判断用户是否有ROLE_ADMIN角色
     * 因此，下面的方法是给所有的角色统一添加 ROLE_ 前缀。
     */
    private List<String> normalizeRoles(List<String> roles) {

        // 创建一个空的List集合，最终这个List集合会被返回。
        List<String> normalizedRoles = new ArrayList<>();

        // 先向空的List集合中添加一个最基本的角色。
        // 这不是必须的，是业务需求，不是技术必须：让所有登录用户都拥有一个基础角色（ROLE_USER），确保每个人在应用内都有最基本的权限
        normalizedRoles.add("ROLE_USER");

        for (String role : roles) {
            if (role.startsWith("SCOPE_")) {
                // SCOPE_ 开头的是 GitHub 的 OAuth2 授权范围，和我应用自身的业务角色无关，不需要混入我的角色体系
                // SCOPE_ 开头是 Spring Security 在处理 OAuth2 登录时，自动将 GitHub 返回的授权范围（scope）加上前缀后转换成的 GrantedAuthority
                continue;
            } else if (!role.startsWith("ROLE_")) {
                normalizedRoles.add("ROLE_" + role);
            } else {
                normalizedRoles.add(role);
            }
        }

        return normalizedRoles;
    }
}