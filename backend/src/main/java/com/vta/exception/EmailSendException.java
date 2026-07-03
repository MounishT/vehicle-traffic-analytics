package com.vta.exception;

import org.springframework.http.HttpStatus;

public class EmailSendException extends ApiException {

    public EmailSendException(String message, Throwable cause) {
        super("Failed to send email: " + message, HttpStatus.INTERNAL_SERVER_ERROR, "EMAIL_SEND_FAILED");
    }
}
