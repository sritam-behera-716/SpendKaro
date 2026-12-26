package com.spendkaro.income.mapper;

import com.spendkaro.income.dto.CreateIncomeRequest;
import com.spendkaro.income.dto.IncomeResponse;
import com.spendkaro.income.entity.Income;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface IncomeMapper {

    Income toEntity(CreateIncomeRequest request);

    IncomeResponse toResponse(Income income);

    List<IncomeResponse> toResponse(List<Income> incomes);

}
