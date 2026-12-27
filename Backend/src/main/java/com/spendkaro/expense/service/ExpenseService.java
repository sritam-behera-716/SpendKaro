package com.spendkaro.expense.service;

import com.spendkaro.balance.service.BalanceService;
import com.spendkaro.common.exception.balance.InsufficientBalanceException;
import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.expense.dto.CreateExpenseRequest;
import com.spendkaro.expense.dto.ExpenseResponse;
import com.spendkaro.expense.dto.UpdateExpenseRequest;
import com.spendkaro.expense.entity.Expense;
import com.spendkaro.expense.mapper.ExpenseMapper;
import com.spendkaro.expense.repository.ExpenseRepository;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;
    private final BalanceService balanceService;

    @Transactional
    public ExpenseResponse createExpense(CreateExpenseRequest request, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Expense expense = expenseMapper.toEntity(request);

        BigDecimal availableBalance = balanceService.getAvailableBalance(user.getId());

        if (expense.getAmount().compareTo(availableBalance) > 0) {
            throw new InsufficientBalanceException("Insufficient balance to create this expense");
        }

        expense.setUser(user);
        expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Transactional(readOnly = true)
    public Page<ExpenseResponse> getAllExpenses(String email, Pageable pageable) {
        return expenseRepository.findAllByUser_Email(email, pageable).map(expenseMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ExpenseResponse getExpenseById(Long expenseId, String email) {
        Expense expense = expenseRepository.findByIdAndUser_Email(expenseId, email).orElseThrow(() -> new ResourceNotFoundException("Expense not found"));
        return expenseMapper.toResponse(expense);
    }

    @Transactional
    public ExpenseResponse updateExpenseById(Long expenseId, @Valid UpdateExpenseRequest request, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Expense expense = expenseRepository.findByIdAndUser_Email(expenseId, email).orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        if (request.amount().compareTo(expense.getAmount()) > 0) {
            BigDecimal increasedAmount = request.amount().subtract(expense.getAmount());
            BigDecimal availableBalance = balanceService.getAvailableBalance(user.getId());
            if (increasedAmount.compareTo(availableBalance) > 0) {
                throw new InsufficientBalanceException("Insufficient balance to update this expense");
            }
        }

        expense.setAmount(request.amount());
        expense.setCategory(request.category());
        expense.setPaymentMode(request.paymentMode());
        expense.setDescription(request.description());
        expense.setExpenseDate(request.expenseDate());

        return expenseMapper.toResponse(expense);
    }

    @Transactional
    public void deleteIncomeById(Long expenseId, String email) {
        long deletedCount = expenseRepository.deleteByIdAndUser_Email(expenseId, email);
        if (deletedCount == 0) {
            throw new ResourceNotFoundException("Expense not found");
        }
    }
}
