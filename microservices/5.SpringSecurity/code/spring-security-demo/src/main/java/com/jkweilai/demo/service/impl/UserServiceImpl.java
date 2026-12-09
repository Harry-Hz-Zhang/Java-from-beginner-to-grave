package com.jkweilai.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jkweilai.demo.config.DBUserDetailsManager;
import com.jkweilai.demo.entity.User;
import com.jkweilai.demo.mapper.UserMapper;
import com.jkweilai.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    // 将 DBUserDetailsManager 注入。
    private final DBUserDetailsManager manager;

    @Override
    public void saveUserDetails(User user) {

        // 封装用户的信息：底层主要是将用户的密码进行加密
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withDefaultPasswordEncoder()    // 指定了密码的编码器。
                .username(user.getUsername())    // 获取用户名
                .password(user.getPassword())    // 获取明文密码
                .build();

        System.out.println("这个密码必然是加密之后的密码：" + userDetails.getPassword());

        // 创建用户：将用户信息保存到数据库当中
        manager.createUser(userDetails);
    }

}
