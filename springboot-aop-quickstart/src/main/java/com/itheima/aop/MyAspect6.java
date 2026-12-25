package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class MyAspect6 {

    @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
    public void pc(){}

    @Before("pc()")
    public void before(JoinPoint joinPoint){
        log.info("before 方法被调用.....");

        //1,获取目标对象
        Object target = joinPoint.getTarget();
        log.info("目标对象:{}",target);

        //2，获取目标类
        String className = joinPoint.getTarget().getClass().getName();
        log.info("目标类:{}",className);
        //3，获取目标方法
        String methodName = joinPoint.getSignature().getName();
        log.info("目标方法:{}",methodName);

        //4，获取目标方法的参数
        Object[] args = joinPoint.getArgs();
        log.info("目标方法的参数:{}",args);
    }

    @Around("pc()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("around..before");
        Object result = pjp.proceed();
        log.info("around..after");
        return result;
    }

    @After("pc()")
    public void after(){
        log.info("after 方法被调用.....");
    }

    @AfterThrowing("pc()")
    public void afterThrow(){
        log.info("afterThrow 方法被调用.....");
    }

    @AfterReturning("pc()")
    public void afterReturn(){
        log.info("afterReturn 方法被调用.....");
    }
}
