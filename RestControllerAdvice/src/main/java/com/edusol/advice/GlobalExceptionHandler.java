package com.edusol.advice;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NullPointerException.class)
    public Map<String, String> handleNullPointerException(NullPointerException nullPointerException){
        Map<String,String> errmap= new HashMap<>();
        errmap.put("Error Msg",nullPointerException.getMessage());
        return errmap;
    }
}
