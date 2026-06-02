package com.re.hackathong.ss8service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before(
            "execution(* com.example.inventory.service.ProductService.deleteProduct(..))"
    )
    public void checkRole(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        String role = (String) args[2];

        if(!"ADMIN".equalsIgnoreCase(role)){
            throw new SecurityException(
                    "Chỉ ADMIN được phép xóa");
        }
    }
}