package com.burhan.anomalyorderapp.domain.exception;

public class AccountLockedException extends BaseException {
    private static final String ERROR_CODE = "ACCOUNT_LOCKED";

    public AccountLockedException(String message) {
        super(ERROR_CODE, message);
    }

    public static AccountLockedException forUsername(String username) {
        return new AccountLockedException(String.format("Account is locked for user: %s", username));
    }
} 