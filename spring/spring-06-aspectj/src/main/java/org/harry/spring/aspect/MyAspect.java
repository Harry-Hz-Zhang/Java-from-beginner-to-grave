package org.harry.spring.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//切面也是一个 Bean，也需要纳入 IOC 容器管理
@Component
@Aspect  // 声明一个切面
@Order(1)
public class MyAspect {
    @Pointcut("execution(* org.harry.spring..*(..))")
    public void pointCut() {}

    @Before("pointCut()")  // 切点 spring 包下的所有子类的所有方法
    public void beforeAdvice(JoinPoint joinPoint){
        System.out.println("前置通知");
    }
    @After("pointCut()")
    public void afterAdvice(){
        System.out.println("后置通知");
    }

    @Around("pointCut()")
    public Object aroundAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("环绕通知开始");
        // 执行目标方法。
//
//        Object retValue = null;
//        try {
//            retValue = proceedingJoinPoint.proceed();
//        } catch (Throwable e) {
//        }
//        不能吞没 e -> 务必让外界知道这个异常的出现

        Object retValue = proceedingJoinPoint.proceed();

        System.out.println("环绕通知结束");
        return retValue;
//        如果不 return，最终是拿不到这个数据的

    }

    @AfterThrowing("pointCut()")
    public void afterThrowingAdvice(){
        System.out.println("异常通知");
    }

    @AfterReturning("pointCut()")
    public void afterReturningAdvice() {
        System.out.println("返回通知");
    }
}
