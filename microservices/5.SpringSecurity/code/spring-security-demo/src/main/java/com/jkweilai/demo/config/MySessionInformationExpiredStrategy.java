package com.jkweilai.demo.config;

import com.alibaba.fastjson2.JSON;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.session.SessionInformationExpiredEvent;
import org.springframework.security.web.session.SessionInformationExpiredStrategy;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

// 会话过期策略接口。
// 会话过期的回调。

public class MySessionInformationExpiredStrategy implements SessionInformationExpiredStrategy {

    @Override
    public void onExpiredSessionDetected(SessionInformationExpiredEvent event) throws IOException, ServletException {
        // 封装数据
        Map<String, Object> map = new HashMap<>();
        map.put("code", -1);
        map.put("msg", "该账号已从其他设备登录");

        // 转换JSON
        String json = JSON.toJSONString(map);

        // 响应JSON
        HttpServletResponse response = event.getResponse();
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().print(json);
    }
}
