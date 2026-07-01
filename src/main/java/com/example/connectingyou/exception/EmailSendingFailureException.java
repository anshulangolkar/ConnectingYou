package com.example.connectingyou.exception;

public class EmailSendingFailureException extends RuntimeException {
    public EmailSendingFailureException(String message) {
        super(message);
    }
}
