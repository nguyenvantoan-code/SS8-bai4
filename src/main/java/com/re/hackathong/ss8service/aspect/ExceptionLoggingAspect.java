package com.re.hackathong.ss8service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* com.example.service.*.*(..))",
            throwing = "ex")
    public void logException(
            JoinPoint joinPoint,
            Exception ex){

        String className =
                joinPoint
                        .getTarget()
                        .getClass()
                        .getSimpleName();

        String methodName =
                joinPoint
                        .getSignature()
                        .getName();

        System.out.println(
                "[SECURITY LOG] "
                        + className
                        + "."
                        + methodName
                        + " -> "
                        + ex.getMessage()
        );
    }
}