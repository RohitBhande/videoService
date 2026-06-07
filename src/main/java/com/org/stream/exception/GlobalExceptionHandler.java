package com.org.stream.exception;

import jdk.jshell.Snippet;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String,Object> handleResourseNotFound(ResourceNotFoundException exception){

        Map<String, Object> error= new HashMap<>();
        error.put("timeStamp", LocalDateTime.now());
        error.put("Status", 404);
        error.put("message",exception.getMessage());

        return error;
    }
}
