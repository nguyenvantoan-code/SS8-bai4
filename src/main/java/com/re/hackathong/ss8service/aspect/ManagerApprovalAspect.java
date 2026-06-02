package com.re.hackathong.ss8service.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ManagerApprovalAspect {

    @Before(
            "@annotation(com.example.annotation.RequireManagerApproval)"
    )
    public void verifyRole() {

        String role =
                RequestContextUtil
                        .getHeader("X-Role");

        if(!"MANAGER".equalsIgnoreCase(role)){
            throw new SecurityException(
                    "Manager approval required");
        }
    }
}