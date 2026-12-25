package com.itheima.aop;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
//@Aspect
public class MyAspect5 {


//    @Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
//    @Before("execution(* com..service.impl.DeptServiceImpl.*(..))")
    /*@Before("execution(* com..service.impl.*.list(..)) ||" +
            "execution(* com..service.impl.*.delete(..))")*/

    @Before("@annotation(com.itheima.anno.LogOperation)")
public void before(){
        log.info("MyAspect5 -> before ...");
    }
}
