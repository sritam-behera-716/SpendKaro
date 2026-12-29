package com.spendkaro.balance.service;

import com.spendkaro.expense.repository.ExpenseRepository;
import com.spendkaro.income.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class BalanceService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;

    @Transactional(readOnly = true)
    public BigDecimal getAvailableBalance(Long userId) {
        BigDecimal incomes = incomeRepository.getTotalIncomesByUserId(userId);
        BigDecimal expenses = expenseRepository.getTotalExpensesByUserId(userId);
        return incomes.subtract(expenses);
    }

}
