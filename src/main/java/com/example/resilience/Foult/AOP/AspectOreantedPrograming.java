package com.example.resilience.Foult.AOP;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AspectOreantedPrograming {

    @Before("execution(* com.example.resilience.Foult.controller.*.*(..))")
    public void printLog(){
        System.out.println("test before");
    }


    @After("target(com.example.resilience.Foult.controller.DemoController)")
    public void printLogafter(){
        System.out.println("test after");
    }

    @Around("")
    public void around(ProceedingJoinPoint point) throws Throwable {
        System.out.println("Around");
        point.proceed();
        System.out.println("Around procide");
    }


}
