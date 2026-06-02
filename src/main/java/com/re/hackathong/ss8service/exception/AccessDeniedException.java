package com.re.hackathong.ss8service.exception;

public class AccessDeniedException
        extends RuntimeException {

    public AccessDeniedException(String message) {
        super(message);
    }
}