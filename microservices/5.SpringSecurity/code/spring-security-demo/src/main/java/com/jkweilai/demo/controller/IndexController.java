package com.jkweilai.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

//@Controller
@RestController
public class IndexController {

    /*@GetMapping("/")
    public String index(){
        return "index";
    }*/

    @GetMapping("/")
    public Map<String, Object> index(){

        // 1. 从SecurityContextHolder中获取当前线程的安全上下文
        SecurityContext context = SecurityContextHolder.getContext();
        // 2. 从安全上下文中获取当前用户的认证信息
        Authentication authentication = context.getAuthentication();
        // 3. 获取当前登录用户的标识（通常是用户名）
        String name = authentication.getName();
        // 4. 获取代表用户身份的主体对象（认证前通常是用户名，认证后是UserDetails等对象）
        Object principal = authentication.getPrincipal();
        // 5. 获取用户的凭证（如密码，认证成功后通常返回null）
        Object credentials = authentication.getCredentials();
        // 6. 获取当前用户被授予的所有权限（角色和权限列表）
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        System.out.println(name);

        //System.out.println(principal);

        User user = (User) principal;
        System.out.println(user.getUsername());
        System.out.println(user.getAuthorities());

        System.out.println(credentials);
        System.out.println(authorities);

        // 封装数据
        Map<String, Object> map = new HashMap<>();
        map.put("code", 0);
        map.put("data", name);

        // 响应JSON
        return map;

    }

}
