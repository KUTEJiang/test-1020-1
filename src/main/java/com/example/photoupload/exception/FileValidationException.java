package com.example.photoupload.exception;

/**
 * 文件验证异常(用于参数验证)
 */
public class FileValidationException extends BaseBusinessException {
    
    public FileValidationException(String message) {
        super(message);
    }
    
    public FileValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
