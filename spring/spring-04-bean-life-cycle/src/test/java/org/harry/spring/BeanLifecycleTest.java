package org.harry.spring;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanLifecycleTest {
    @Test
    public void testLifecycle(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        User userBean = applicationContext.getBean("userBean", User.class);

        User userBean_ = applicationContext.getBean("userBean", User.class);

        System.out.println("4.使用Bean：" + userBean);

        // 只有正常关闭spring容器才会执行销毁方法
        ClassPathXmlApplicationContext context = (ClassPathXmlApplicationContext) applicationContext;
        // 如果是 ApplicationContext 则没有 close 方法
        context.close();
    }
    //    需要注意的：
    //       第一：只有正常关闭spring容器，bean的销毁方法才会被调用。
    //       第二：ClassPathXmlApplicationContext类才有close()方法。
    //       第三：配置文件中的init-method指定初始化方法。destroy-method指定销毁方法。

    //    输出：
    //            1.无参构造方法，实例化Bean
    //            2.Bean属性赋值，给 name 赋值
    //            3.初始化Bean
    //            4.使用Bean：org.harry.spring.User@492691d7
    //            5.销毁Bean
}
