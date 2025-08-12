package com.example.notification_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.Getter;
import lombok.Setter;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(ModelConflictException.class)
    public ErrorResponse handleConflictException(ModelConflictException ex) {
        return new ErrorResponse(ex.getMessage());
    }

    @Getter
    @Setter
    public static class ErrorResponse {
        private String errorMessage;    
        
        public ErrorResponse(String message) {
            this.errorMessage = message;
        }
    }
}
