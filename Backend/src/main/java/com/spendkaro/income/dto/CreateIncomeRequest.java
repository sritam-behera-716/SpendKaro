package com.spendkaro.income.dto;

import com.spendkaro.income.entity.IncomeCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateIncomeRequest(

        @NotBlank(message = "Source is required")
        @Size(max = 100, message = "Source maximum length is 100")
        String source,

        @NotNull(message = "Income amount is required")
        @DecimalMin(value = "0.01")
        @Digits(integer = 17, fraction = 2)
        @Positive(message = "Amount must be positive")
        BigDecimal amount,

        @NotNull(message = "Income category is required")
        IncomeCategory category,

        @Size(max = 255, message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Income date is required")
        LocalDate incomeDate

) {
}
