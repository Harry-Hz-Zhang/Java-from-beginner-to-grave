package com.jkweilai.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jkweilai.demo.entity.User;

public interface UserService extends IService<User> {

    void saveUserDetails(User user);
}
