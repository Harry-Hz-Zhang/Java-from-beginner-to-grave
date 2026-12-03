package org.harry.spring;

// 具体工厂（没有定义接口/（抽象工厂））
// 把这个类叫做 FactoryBean
public class OrderFactory {

    public Order get(){
        return new Order();
    }
}
