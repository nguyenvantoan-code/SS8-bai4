package com.re.hackathong.ss8service.aspect;

import org.springframework.web.context.request.*;

public class RequestContextUtil {

    public static String getHeader(String name){

        ServletRequestAttributes attrs =
                (ServletRequestAttributes)
                        RequestContextHolder.getRequestAttributes();

        return attrs
                .getRequest()
                .getHeader(name);
    }
}