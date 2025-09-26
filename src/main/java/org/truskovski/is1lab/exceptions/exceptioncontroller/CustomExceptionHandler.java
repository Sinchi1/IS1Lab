package org.truskovski.is1lab.exceptions.exceptioncontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.truskovski.is1lab.exceptions.ValidationException;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(ValidationException validationException){
        Map<String,Object> map = new HashMap<>();
        map.put("Status", HttpStatus.BAD_REQUEST.value());
        map.put("Message", validationException.getMessage());
        return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);
    }
}
