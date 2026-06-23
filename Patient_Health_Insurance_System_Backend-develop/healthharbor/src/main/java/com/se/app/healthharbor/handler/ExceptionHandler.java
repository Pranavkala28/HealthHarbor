package com.se.app.healthharbor.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;
@RestControllerAdvice
public class ExceptionHandler {

        @org.springframework.web.bind.annotation.ExceptionHandler(IllegalStateException.class)
        public ResponseEntity<?> handleException(IllegalStateException exception){
            return ResponseEntity.badRequest().body(exception.getMessage());
        }

        @org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<?> handleException(MethodArgumentNotValidException exception){
            String errorMessages = exception.getBindingResult().getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .collect(Collectors.joining(","));
            return ResponseEntity.badRequest().body(errorMessages);
        }
}
