package com.re.hackathong.ss8service.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around(
            "execution(* com.example.inventory.service.ProductService.inspectInventory(..))"
    )
    public Object trackExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println(
                "Inspect Inventory executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}