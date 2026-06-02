package com.re.hackathong.ss8service.aspect;

import com.re.hackathong.ss8service.entity.ErrorLog;
import com.re.hackathong.ss8service.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ErrorLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut =
                    "execution(* com.example.service.*.*(..))",
            throwing = "ex")
    public void logError(
            JoinPoint joinPoint,
            Exception ex) {

        ErrorLog log = new ErrorLog();

        log.setTimestamp(LocalDateTime.now());

        log.setMethodName(
                joinPoint.getSignature().getName());

        log.setExceptionMessage(
                ex.getMessage());

        errorLogRepository.save(log);
    }
}