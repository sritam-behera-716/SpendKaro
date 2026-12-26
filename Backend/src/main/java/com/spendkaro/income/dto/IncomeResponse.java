package com.spendkaro.income.dto;

import com.spendkaro.income.entity.IncomeCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

public record IncomeResponse(
        Long id,
        String source,
        BigDecimal amount,
        IncomeCategory category,
        String description,
        LocalDate incomeDate
) {
}
