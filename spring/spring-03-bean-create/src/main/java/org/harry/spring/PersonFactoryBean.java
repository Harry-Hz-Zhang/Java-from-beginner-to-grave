package org.harry.spring;

import org.springframework.beans.factory.FactoryBean;

// FactoryBean在Spring中是一个接口。被称为“工厂Bean”。
// “工厂Bean” 是一种特殊的Bean。
// 所有的“工厂Bean”都是用来协助Spring框架来创建其他Bean对象的。
public class PersonFactoryBean implements FactoryBean<Person> {
    @Override
    public Person getObject() throws Exception {
        return new Person();
    }
    @Override
    public Class<?> getObjectType() {
        return null;
    }
    @Override
    public boolean isSingleton() {
        // true表示单例
        // false表示原型
        return true;
    }
}