package com.jkweilai.demo.config;

import com.alibaba.fastjson2.JSON;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    // 这个方法的调用时机：当用户登录成功之后，以下回调函数会自动被执行。
    // 通常在这个方法中给前端系统返回成功的JSON。
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        // authentication 是一个“认证信息”对象
        // 通过 “认证信息”对象可以获取：认证主体、用户关联的权限等。
        Object principal = authentication.getPrincipal();

        // 从认证信息当中获取用户关联的权限列表
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        // 这是凭证：凭证通常是密码，为了安全起见，security框架已经自动将这个认证信息中的密码信息清除了。
        Object credentials = authentication.getCredentials();
        System.out.println("凭证 = " + credentials);

        // 准备好数据，这个数据最终会响应到前端系统上。
        Map<String, Object> map = new HashMap<>();
        map.put("code", "1");
        map.put("msg", "登录成功");
        map.put("data", principal);
        map.put("credentials", credentials);
        map.put("authorities", authorities);

        // 响应（正常来说封装R.）
        String json = JSON.toJSONString(map);

        // 响应json
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(json);

    }
}
