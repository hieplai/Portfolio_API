package com.example.portfolio_be.controller.exception;

public class FileInvalidException extends RuntimeException {
    public FileInvalidException(String message) {
        super(message);
    }
}
