package com.re.hackathong.ss8service.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpAspect {

    @Before("@annotation(com.example.annotation.RequireOtp)")
    public void verifyOtp() {

        String otp =
                RequestContextUtil
                        .getHeader("X-OTP");

        if(!"123456".equals(otp)){
            throw new SecurityException(
                    "OTP không hợp lệ");
        }
    }
}