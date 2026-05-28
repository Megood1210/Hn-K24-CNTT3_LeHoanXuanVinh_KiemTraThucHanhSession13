package com.booklibrarymanagement.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {
    @Pointcut("execution(* com.booklibrarymanagement.service.*.*(..))")
    public void serviceMethods() {
    }

    @Before("serviceMethods()")
    public void beforeMethod(JoinPoint joinPoint) {

        log.info("Method: {} | Args: {}", joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void afterReturning(JoinPoint joinPoint, Object result) {
        log.info("Method: {} | Return: {}", joinPoint.getSignature().getName(), result);
    }

    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void afterThrowing(JoinPoint joinPoint, Exception ex) {
        log.error("Method: {} | Error: {}", joinPoint.getSignature().getName(), ex.getMessage());
    }
}