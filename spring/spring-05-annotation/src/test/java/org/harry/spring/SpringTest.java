package org.harry.spring;

import org.harry.spring.bean1.UserController;
import org.harry.spring.bean4.SpringConfiguration;
import org.harry.spring.bean4.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {
    @Test
    public void test1() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean1.xml");

        Object o1 = applicationContext.getBean("userControllerBean");
        Object o2 = applicationContext.getBean("userServiceBean");
        Object o3 = applicationContext.getBean("UserDaoImplForOracleBean");
        System.out.println(o1 + "\n" + o2 + "\n" + o3);

        UserController userController = (UserController)o1;
//        userController.save();
//        目前还没有注入，只是实例化了而已
    }

    @Test
    public void test2() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        //B的无参数构造方法执行
        //E的无参数构造方法执行
        //F的无参数构造方法执行
    }

    @Test
    public void test3_Value(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Object user = applicationContext.getBean("user");
        System.out.println(user);
    }

    @Test
    public void test4(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean1.xml");
        Object o1 = applicationContext.getBean("userControllerBean");
        System.out.println(o1);

        UserController userController = (UserController)o1;
        userController.save();
    }

    @Test
    public void test5() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean4.xml");
        Object o1 = applicationContext.getBean("userControllerBean");
        System.out.println(o1);

        org.harry.spring.bean4.UserController userController = (org.harry.spring.bean4.UserController) o1;
        userController.save();
    }

    @Test
    public void testNoXml(){
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(SpringConfiguration.class);
        UserService userService = applicationContext.getBean("userServiceBean", UserService.class);
        userService.save();
        UserService myUserService = applicationContext.getBean("myUserService", UserService.class);
        myUserService.save();
    }
}
