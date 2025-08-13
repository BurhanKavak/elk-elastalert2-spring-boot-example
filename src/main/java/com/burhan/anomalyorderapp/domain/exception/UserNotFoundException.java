package com.burhan.anomalyorderapp.domain.exception;

public class UserNotFoundException extends BaseException {
    private static final String ERROR_CODE = "USER_NOT_FOUND";

    public UserNotFoundException(String message) {
        super(ERROR_CODE, message);
    }

    public static UserNotFoundException withUsername(String username) {
        return new UserNotFoundException(String.format("User not found with username: %s", username));
    }

    public static UserNotFoundException withId(Long id) {
        return new UserNotFoundException(String.format("User not found with id: %d", id));
    }
} 