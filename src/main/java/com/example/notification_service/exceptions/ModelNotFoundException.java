package com.example.notification_service.exceptions;

public class ModelNotFoundException extends RuntimeException {
    public ModelNotFoundException(String errorMessage) {
        super(errorMessage);
    }
}
