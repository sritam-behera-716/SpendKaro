package com.spendkaro.common.exception;

import com.spendkaro.common.dto.ApiResponse;
import com.spendkaro.common.exception.balance.InsufficientBalanceException;
import com.spendkaro.common.exception.otp.InvalidOtpException;
import com.spendkaro.common.exception.otp.MaxAttemptReachedException;
import com.spendkaro.common.exception.otp.OtpExpiredException;
import com.spendkaro.common.exception.resource.ResourceConflictException;
import com.spendkaro.common.exception.resource.ResourceDeleteException;
import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.common.exception.resource.ResourceUpdateException;
import com.spendkaro.common.exception.user.EmailAlreadyVerifiedException;
import com.spendkaro.common.util.ResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle other exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnreadableMessage(Exception e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle unreadable JSON body
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnreadableMessage() {
        return ResponseEntity.badRequest().body(ResponseUtil.error("Request body is missing"));
    }

    // Handle invalid request body
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleInvalidRequestBody(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(ResponseUtil.error("Validation failed", errors));
    }

    // Handle resource conflict
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceConflictException(ResourceConflictException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ResponseUtil.error(e.getMessage()));
    }

    // Handle resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseUtil.error(e.getMessage()));
    }

    // Handle otp expired
    @ExceptionHandler(OtpExpiredException.class)
    public ResponseEntity<ApiResponse<Void>> handleOtpExpired(OtpExpiredException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle invalid otp exception
    @ExceptionHandler(InvalidOtpException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidOtpException(InvalidOtpException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle users email already verified
    @ExceptionHandler(EmailAlreadyVerifiedException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmailVerifiedException(EmailAlreadyVerifiedException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle maximum attempt reached
    @ExceptionHandler(MaxAttemptReachedException.class)
    public ResponseEntity<ApiResponse<Void>> handleMaxAttemptReachedException(InvalidOtpException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle insufficient balance
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ApiResponse<Void>> handleInsufficientBalanceException(InsufficientBalanceException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle resource update
    @ExceptionHandler(ResourceUpdateException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceUpdateException(ResourceUpdateException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

    // Handle resource delete
    @ExceptionHandler(ResourceDeleteException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceDeleteException(ResourceDeleteException e) {
        return ResponseEntity.badRequest().body(ResponseUtil.error(e.getMessage()));
    }

}
