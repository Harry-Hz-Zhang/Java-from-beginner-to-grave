package org.harry.spring.bean3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("user")
public class User {

    // 当属性的类型是简单类型时，可以使用@Value注解进行注入。
    @Value(value = "zhangsan")
    private String name;
    @Value("20") // 不用加上 value = 也可
    private int age;

    //    对于同一个属性来讲，setter 方法上的注解 优先级 更高
    //    // @Value注解可以直接使用在属性上，也可以使用在setter方法上。
    //    @Value("李四")
    //    public void setName(String name) {
    //        this.name = name;
    //    }
    //    @Value("30")
    //    public void setAge(int age) {
    //        this.age = age;
    //    }

    //    不支持使用在静态方法身上
    //    @Value("11")
    //    public static void setA(int age) {
    //        this.age = age;
    //    }

    //    其实只要是一个方法就可以，直接加上就会注入，不需要叫做 setter 也可
    //    @Value("30")
    //    public void XXX(int age) {
    //        this.age = age;
    //    }

    //    构造方法也可以使用：因为 Target({ElementType.PARAMETER})
    //    public User(@Value("隔壁老王") String name, @Value("33") int age) {
    //        this.name = name;
    //        this.age = age;
    //    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
