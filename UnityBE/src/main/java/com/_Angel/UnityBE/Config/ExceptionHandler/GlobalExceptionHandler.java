package com._Angel.UnityBE.Config.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<?> NoResourceFound(NoResourceFoundException exception){
         Map<String, String> error = new HashMap<>();
         error.put("message", exception.getMessage());
         error.put("status", exception.getStatusCode().toString());
         return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<?> NoSuchElement(NoSuchElementException exception){
        Map<String, String> error = new HashMap<>();
        
        error.put("message", exception.getMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);        
    }

    @ExceptionHandler(UnityCustomException.class)
    public ResponseEntity<?> UnityCustomException(UnityCustomException exception){
        Map<String, Object> error = new HashMap<>();

        error.put("message", exception.getMessage());
        error.put("status", exception.getStatus());
        return new ResponseEntity<>(error, exception.getStatus());

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> MethodArgumentNotValid(MethodArgumentNotValidException exception){
        HashMap<String, Object> error = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(x->{
            error.put(x.getField(), x.getDefaultMessage());
        });
        error.put("status", exception.getStatusCode());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<?> NullPointer(NullPointerException exception){
        HashMap<String, Object> error = new HashMap<>();

        error.put("message", exception.getMessage());
        error.put("cause", exception.getCause());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> HttpMessageNotReadable(HttpMessageNotReadableException exception){
        HashMap<String, Object> error = new HashMap<>();

        error.put("message", exception.getMessage());
        error.put("status", HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
