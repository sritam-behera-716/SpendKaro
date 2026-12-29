package com.spendkaro.income.controller;

import com.spendkaro.common.dto.ApiResponse;
import com.spendkaro.common.util.ResponseUtil;
import com.spendkaro.income.dto.CreateIncomeRequest;
import com.spendkaro.income.dto.IncomeResponse;
import com.spendkaro.income.dto.UpdateIncomeRequest;
import com.spendkaro.income.service.IncomeService;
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
@RequestMapping("/api/income")
public class IncomeController {

    private final IncomeService incomeService;

    @PostMapping
    public ResponseEntity<ApiResponse<IncomeResponse>> createIncome(@Valid @RequestBody CreateIncomeRequest request, Authentication authentication) {
        IncomeResponse response = incomeService.createIncome(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("Income created successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<IncomeResponse>>> getAllIncomesOfUser(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Authentication authentication) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "incomeDate"));
        Page<IncomeResponse> response = incomeService.getAllIncomes(authentication.getName(), pageable);
        return ResponseEntity.ok(ResponseUtil.success("Incomes fetched successfully", response));
    }

    @GetMapping("/{incomeId}")
    public ResponseEntity<ApiResponse<IncomeResponse>> getIncomeOfUser(@PathVariable Long incomeId, Authentication authentication) {
        IncomeResponse response = incomeService.getIncomeById(incomeId, authentication.getName());
        return ResponseEntity.ok(ResponseUtil.success("Income fetched successfully", response));
    }

    @PutMapping("/{incomeId}")
    public ResponseEntity<ApiResponse<IncomeResponse>> updateIncomeOfUser(@PathVariable Long incomeId, @Valid @RequestBody UpdateIncomeRequest request, Authentication authentication) {
        IncomeResponse response = incomeService.updateIncomeById(incomeId, request, authentication.getName());
        return ResponseEntity.ok(ResponseUtil.success("Income updated successfully", response));
    }

    @DeleteMapping("/{incomeId}")
    public ResponseEntity<Object> deleteIncomeOfUser(@PathVariable Long incomeId, Authentication authentication) {
        incomeService.deleteIncomeById(incomeId, authentication.getName());
        return ResponseEntity.noContent().build();
    }

}
