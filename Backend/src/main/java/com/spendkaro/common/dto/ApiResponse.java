package com.spendkaro.common.dto;

import java.time.Instant;

public record ApiResponse<T>(boolean status, String message, T data, Instant timestamp) {
}
