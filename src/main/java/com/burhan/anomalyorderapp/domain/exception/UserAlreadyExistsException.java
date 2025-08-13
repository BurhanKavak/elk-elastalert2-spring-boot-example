package com.burhan.anomalyorderapp.domain.exception;

public class UserAlreadyExistsException extends BaseException {
    private static final String ERROR_CODE = "USER_ALREADY_EXISTS";

    public UserAlreadyExistsException(String message) {
        super(ERROR_CODE, message);
    }

    public static UserAlreadyExistsException withUsername(String username) {
        return new UserAlreadyExistsException(String.format("User already exists with username: %s", username));
    }
} 