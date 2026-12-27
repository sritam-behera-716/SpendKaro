package com.spendkaro.expense.dto;

import com.spendkaro.expense.entity.ExpenseCategory;
import com.spendkaro.expense.entity.PaymentMode;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(
        Long id,
        BigDecimal amount,
        ExpenseCategory category,
        PaymentMode paymentMode,
        String description,
        LocalDate expenseDate
) {
}
