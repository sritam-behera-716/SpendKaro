package com.spendkaro.common.exception.otp;

public class MaxAttemptReachedException extends RuntimeException {
    public MaxAttemptReachedException(String message) {
        super(message);
    }
}
