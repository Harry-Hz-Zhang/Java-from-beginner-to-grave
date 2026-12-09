package com.jkweilai.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

// 前后端分离
@RestController
@RequestMapping("/api")
public class TestController {

    // 不需要保护
    @GetMapping("/public")
    public ResponseEntity<?> publicEndpoint() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "这是一个公开的端点");
        return ResponseEntity.ok(response);
    }

    // 受保护的端点
    @GetMapping("/protected")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> protectedEndpoint(Authentication authentication) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "这是一个受保护的端点");
        response.put("username", authentication.getName());
        response.put("authorities", authentication.getAuthorities());
        return ResponseEntity.ok(response);
    }
}