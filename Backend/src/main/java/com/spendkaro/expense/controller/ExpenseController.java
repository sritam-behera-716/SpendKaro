package com.spendkaro.expense.controller;

import com.spendkaro.common.dto.ApiResponse;
import com.spendkaro.common.util.ResponseUtil;
import com.spendkaro.expense.dto.CreateExpenseRequest;
import com.spendkaro.expense.dto.ExpenseResponse;
import com.spendkaro.expense.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(@Valid @RequestBody CreateExpenseRequest request, Authentication authentication) {
        ExpenseResponse response = expenseService.createExpense(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("Expense created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ExpenseResponse>>> getAllExpensesOfUser(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Authentication authentication) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "expenseDate"));
        Page<ExpenseResponse> expenses = expenseService.getAllExpenses(authentication.getName(), pageable);
        return ResponseEntity.ok(ResponseUtil.success("Expenses fetched successfully", expenses));
    }

    @GetMapping("/{expenseId}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseOfUser(@PathVariable Long expenseId, Authentication authentication) {
        ExpenseResponse response = expenseService.getIncomeById(expenseId, authentication.getName());
        return ResponseEntity.ok(ResponseUtil.success("Expense fetched successfully", response));
    }

}
