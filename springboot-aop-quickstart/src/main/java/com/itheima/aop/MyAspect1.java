package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
//@Aspect
public class MyAspect1 {

    @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
    public void pc(){}

    @Before("pc()")
    public void before(){
        log.info("before 方法被调用.....");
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
