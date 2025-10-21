package com.example.photoupload.exception;

/**
 * 业务异常基类
 */
public class BaseBusinessException extends RuntimeException {
    
    public BaseBusinessException(String message) {
        super(message);
    }
    
    public BaseBusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
