package org.harry.spring.common;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class TimerInvocationHandler implements InvocationHandler {
    // 目标对象
    private Object target;
    // 通过构造方法来传目标对象
    public TimerInvocationHandler(Object target) {
        this.target = target;
    }
    // 在代理对象调用代理方法的时候，以下的invoke回调会被自动调用。
    /*
        关于调用处理器invoke方法中的3个参数：
            第一个参数：Object proxy
                invoke方法被调用的时候，自动给我们传递过来了代理对象的引用。
            第二个参数：Method method
                目标对象上的目标方法。
            第三个参数：Object[] args
                目标方法上的参数。
        重点：
            通过 method + args 就可以调用目标对象上的目标方法了。
     */
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // 前增强
        long start = System.currentTimeMillis();

        // 核心业务代码。（执行目标对象上的目标方法。）
        Object retValue = method.invoke(target, args);

        // 后增强
        long end = System.currentTimeMillis();
        System.out.println("哪个类的哪个方法执行耗时"+(end - start)+"毫秒");

        // 必须将目标对象的目标方法的返回值返回。
        return retValue;
    }
}
