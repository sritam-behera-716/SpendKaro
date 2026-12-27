package com.spendkaro.expense.mapper;

import com.spendkaro.expense.dto.CreateExpenseRequest;
import com.spendkaro.expense.dto.ExpenseResponse;
import com.spendkaro.expense.entity.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ExpenseMapper {
    Expense toEntity(CreateExpenseRequest request);

    ExpenseResponse toResponse(Expense expense);
}
