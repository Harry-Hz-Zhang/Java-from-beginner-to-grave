package org.harry.spring;

import org.harry.spring.config.SpringConfig;
import org.harry.spring.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class AOPTest {
    @Test
    public void testAOP(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        OrderService orderService = applicationContext.getBean("orderService", OrderService.class);
        RuntimeException exception = assertThrowsExactly(RuntimeException.class, orderService::generate);
        assertEquals("异常", exception.getMessage());
    }

    @Test
    public void testAOPWithAllAnnotation(){
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(SpringConfig.class);
        OrderService orderService = applicationContext.getBean("orderService", OrderService.class);
        RuntimeException exception = assertThrowsExactly(RuntimeException.class, orderService::generate);
        assertEquals("异常", exception.getMessage());

//        如果目标没有执行，只有环绕

//        环绕通知开始
//                前置通知
//        订单已生成！
//        返回通知
//                后置通知  -> 只要目标方法执行，后置一定会执行
//        环绕通知结束

    }
//    通过测试得知，当发生异常之后，后置通知也会执行。
//    出现异常之后，如果未捕获该异常，返回通知和环绕通知的结束部分不会执行。
//    出现异常之后，如果捕获了该异常，返回通知不会执行，但环绕通知的结束部分会执行。


}
