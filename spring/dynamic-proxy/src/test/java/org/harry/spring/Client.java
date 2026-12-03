package org.harry.spring;

import org.harry.spring.common.ProxyUtil;
import org.harry.spring.service.OrderService;
import org.harry.spring.service.ProductService;
import org.harry.spring.service.impl.OrderServiceImpl;
import org.harry.spring.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Client {
    @Test
    public void test1() {
        // 第一步：创建目标对象
        OrderService target = new OrderServiceImpl();
        // 第二步：创建代理对象
        // JDK 动态代理，会在内存中动态生成这个代理类，内存中已经有这个类了
        // 下面这个代码不仅是在内存中生成代理对象，同时还会将代理类对象创建出来，做了两件事
        //  Proxy类全名：java.lang.reflect.Proxy。这是JDK提供的一个类（所以称为JDK动态代理）。主要是通过这个类在内存中生成代理类的字节码。
        //  其中newProxyInstance()方法有三个参数：
        /*
        *  重点：关于 Proxy.newProxyInstance() 这个方法的三个传入参数？
        *              第一个参数：类加载器。
        *                        在内存中生成了字节码，要想执行这个字节码，也是需要先把这个字节码加载到内存当中的。
        *                        所以要指定使用哪个类加载器加载。
                       第二个参数：接口类型。
        *                        代理类和目标类实现相同的接口，所以要通过这个参数告诉JDK动态代理生成的类要实现哪些接口。
                       第三个参数：调用处理器。 这一个回调函数
        *                        这是一个JDK动态代理规定的接口，接口全名：java.lang.reflect.InvocationHandler。
        *                        显然这是一个回调接口，也就是说调用这个接口中方法的程序已经写好了，就差这个接口的实现类了。
        *
        * */
        OrderService orderServiceProxy = (OrderService) ProxyUtil.newProxyInstance(target);
        // 第三步：调用代理对象的代理方法  注册在处理器中的 handler 才会被调用
        orderServiceProxy.detail();
        orderServiceProxy.modify();
        orderServiceProxy.generate();
    }

    @Test
    public void test2() {
        ProductService target = new ProductServiceImpl();
//        Object o = (ProductService) Proxy.newProxyInstance(target.getClass().getClassLoader(), target.getClass().getInterfaces(), new InvocationHandler() {
//            @Override
//            public Object invoke(Object proxy, Method method, Object[] args)  throws Throwable {
//                long start = System.currentTimeMillis();
//                Object result = method.invoke(target, args);
//                long cost = System.currentTimeMillis() - start;
//                System.out.println(cost);
//                return result;
//            }
//        });

//        使用 lamda 表达式
        Object o = (ProductService) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),
                target.getClass().getInterfaces(),
                (proxyObj, method, args) -> {
                    long start = System.currentTimeMillis();
                    Object result = method.invoke(target, args);
                    long cost = System.currentTimeMillis() - start;
                    System.out.println(cost);
                    return result;
                });


    }
}
