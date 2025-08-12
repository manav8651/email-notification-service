package com.example.notification_service.exceptions;

public class ModelConflictException extends RuntimeException {
    public ModelConflictException(String errorMessage) {
        super(errorMessage);
    }
}
