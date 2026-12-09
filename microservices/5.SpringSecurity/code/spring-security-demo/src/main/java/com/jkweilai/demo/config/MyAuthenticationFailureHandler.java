package com.jkweilai.demo.config;

import com.alibaba.fastjson2.JSON;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

// 登录失败之后的回调函数。
public class MyAuthenticationFailureHandler implements AuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {

        // 获取异常信息
        String exceptionMsg = exception.getLocalizedMessage();

        // 封装数据
        Map<String, Object> map = new HashMap<>();
        map.put("code", "-1");
        map.put("msg", "用户名不存在或者密码错误");
        map.put("exceptionMsg", exceptionMsg);

        // 响应JSON
        String json = JSON.toJSONString(map);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(json);
    }
}
