package com.vta.exception;

import org.springframework.http.HttpStatus;

public class AiServiceException extends ApiException {

    public AiServiceException(String message) {
        super("AI Service error: " + message, HttpStatus.SERVICE_UNAVAILABLE, "AI_SERVICE_ERROR");
    }

    public AiServiceException(String message, Throwable cause) {
        super("AI Service error: " + message, HttpStatus.SERVICE_UNAVAILABLE, "AI_SERVICE_ERROR");
    }
}
