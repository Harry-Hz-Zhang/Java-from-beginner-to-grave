package org.harry.spring.bean1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

// value 属性指定 name Bean
@Controller(value = "userControllerBean")
// 如果不起名字，默认是 UserController 也就是简类的名字，也就是 userController
public class UserController {

//    @Autowired
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

//    public UserController() { }  // spring 会默认选择无参数构造方法
//    当这个 Bean 中只有一个构造方法，且这个方法的传入参数是 userService，spring 框架会自动寻找
//    @Autowired 就可以省略

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void save() {
        userService.save();
    }
}
