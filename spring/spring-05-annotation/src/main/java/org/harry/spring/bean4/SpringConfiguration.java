package org.harry.spring.bean4;

import org.harry.spring.bean4.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"org.harry.spring.bean4"})
public class SpringConfiguration {

    // 将自己new的对象纳入IoC容器的管理
    @Bean("myUserService")
    public UserService getUserService() {
        // 虽然是自己 new 的对象。如果对象中属性需要注入，Spring IoC容器会自动注入。不需要担心null。
        return new UserService();
    }
}
