package org.harry.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.BeanIsNotAFactoryException;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SpringInstantiationTest {
    @Test
    public void testSimpleFactory() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Star star = applicationContext.getBean("starBean", Star.class);
        System.out.println(star);
    }

    @Test
    public void testSelfFactoryBean(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Order orderBean = applicationContext.getBean("orderBean", Order.class);
        System.out.println(orderBean);
    }

    @Test
    public void testFactoryBean(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Person personBean = applicationContext.getBean("personBean", Person.class);
        System.out.println(personBean);

        Person personBean2 = applicationContext.getBean("personBean", Person.class);
        System.out.println(personBean2 == personBean);
    }

    @Test
    public void testDate(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student studentBean = applicationContext.getBean("studentBean", Student.class);
        System.out.println(studentBean);
    }

    /**
     * 测试 & 前缀的作用。
     * 一个 FactoryBean 在容器里存了两份东西：
     * 不带 & 拿到的是工厂造出来的对象，带 & 拿到的是工厂本身。
     */
    @Test
    public void testAmpPrefix(){
        // 不带 &：拿到 Person，说明容器里存的是产物
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Object product = applicationContext.getBean("personBean");
        System.out.println("getBean(\"personBean\")  = " + product.getClass().getName());
        assertInstanceOf(Person.class, product);
        // 带 &：拿到 PersonFactoryBean，说明工厂本身也在容器里
        Object factory = applicationContext.getBean("&personBean");
        System.out.println("getBean(\"&personBean\") = " + factory.getClass().getName());
        assertInstanceOf(PersonFactoryBean.class, factory);
        // 两者不是同一个对象
        assertNotSame(product, factory);
        // 拿到工厂后，可以问它自己的事情
        FactoryBean<?> factoryBean = (FactoryBean<?>) factory;
        System.out.println("isSingleton()   = " + factoryBean.isSingleton());
        System.out.println("getObjectType() = " + factoryBean.getObjectType());
        // dateBean 也是一样的道理
        System.out.println("getBean(\"dateBean\")  = " + applicationContext.getBean("dateBean").getClass().getName());
        System.out.println("getBean(\"&dateBean\") = " + applicationContext.getBean("&dateBean").getClass().getName());
    }

    /**
     * 测试给普通 bean 加 & 会怎样。
     * studentBean 没有实现 FactoryBean，所以带 & 去取会直接报错。
     */
    @Test
    public void testAmpPrefixOnNormalBean(){

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 正常取：可以拿到
        Student studentBean = applicationContext.getBean("studentBean", Student.class);
        System.out.println(studentBean);
        // 加 & 去取：报异常，因为 studentBean 不是工厂
        assertThrows(BeanIsNotAFactoryException.class, () -> {
            applicationContext.getBean("&studentBean");
        });
        System.out.println("studentBean 不是 FactoryBean，加 & 取会抛 BeanIsNotAFactoryException");
    }
}
