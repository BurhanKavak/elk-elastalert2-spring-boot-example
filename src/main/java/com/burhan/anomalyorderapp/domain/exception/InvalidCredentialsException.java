package com.burhan.anomalyorderapp.domain.exception;

public class InvalidCredentialsException extends BaseException {
    private static final String ERROR_CODE = "INVALID_CREDENTIALS";

    public InvalidCredentialsException() {
        super(ERROR_CODE, "Invalid username or password");
    }
} 