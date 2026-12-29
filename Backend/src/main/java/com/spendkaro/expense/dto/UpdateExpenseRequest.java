package com.spendkaro.expense.dto;

import com.spendkaro.expense.entity.ExpenseCategory;
import com.spendkaro.expense.entity.PaymentMode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateExpenseRequest(

        @NotNull(message = "Expense amount is required")
        @DecimalMin(value = "0.01")
        @Digits(integer = 17, fraction = 2)
        @Positive(message = "Amount must be positive")
        BigDecimal amount,

        @NotNull(message = "Expense category is required")
        ExpenseCategory category,

        @NotNull(message = "Payment mode is required")
        PaymentMode paymentMode,

        @Size(max = 255, message = "Description cannot exceed 255 characters")
        String description,

        @NotNull(message = "Expense date is required")
        LocalDate expenseDate

) {
}
