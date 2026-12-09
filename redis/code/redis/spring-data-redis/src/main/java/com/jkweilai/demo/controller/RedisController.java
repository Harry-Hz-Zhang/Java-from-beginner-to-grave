package com.jkweilai.demo.controller;

import com.jkweilai.demo.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/redis")
@RestController
@RequiredArgsConstructor
public class RedisController {

    private final RedisService redisService;

    @PostMapping("/set")
    public String setValue(@RequestParam String key, @RequestParam String value) {
        redisService.set(key, value);
        return "set key-value success : " + key + "=" + value;
    }

    @GetMapping("/get/{key}")
    public Object getValue(@PathVariable("key") String key) {
        return redisService.getValue(key);
    }

    @DeleteMapping("/delete/{key}")
    public String deleteKey(@PathVariable("key") String key) {
        redisService.deleteKey(key);
        return "delete success : " + key;
    }

    @GetMapping("/has/{key}")
    public String hasKey(@PathVariable("key") String key) {
        return redisService.hasKey(key) ? "存在" + key : "不存在" + key;
    }

}