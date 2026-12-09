package com.jkweilai.demo.controller;

import com.jkweilai.demo.entity.User;
import com.jkweilai.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasAuthority('USER_LIST')")
    //@PreAuthorize("hasRole('ADMIN') and authentication.name == 'admin'")
    @GetMapping("/list")
    public List<User> list(){
        return userService.list();
    }

    @PreAuthorize("hasAuthority('USER_ADD')")
    //@PreAuthorize("hasRole('ROOT')")
    // 等于这个方法是一个用户注册的web接口。
    // 最开始的时候，我们是直接执行SQL脚本进行用户信息的保存的。
    @PostMapping("/add")
    public void add(@RequestBody User user){
        userService.saveUserDetails(user);
    }

}
