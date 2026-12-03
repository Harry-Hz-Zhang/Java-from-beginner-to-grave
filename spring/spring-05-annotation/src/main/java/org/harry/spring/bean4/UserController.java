package org.harry.spring.bean4;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

// value 属性指定 name Bean
@Controller(value = "userControllerBean")
// 如果不起名字，默认是 UserController 也就是简类的名字，也就是 userController
public class UserController {

//    @Autowired
    @Resource(name = "userServiceBean")
    private UserService userService;

    public void save() {
        userService.save();
    }
}
