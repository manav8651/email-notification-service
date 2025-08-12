package com.example.notification_service.exceptions;

public class ModelBadRequestException extends RuntimeException {
    public ModelBadRequestException(String errorMessage) {
        super(errorMessage);
    }
}
