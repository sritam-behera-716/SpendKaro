package com.spendkaro.income.service;

import com.spendkaro.balance.service.BalanceService;
import com.spendkaro.common.exception.resource.ResourceDeleteException;
import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.common.exception.resource.ResourceUpdateException;
import com.spendkaro.income.dto.CreateIncomeRequest;
import com.spendkaro.income.dto.IncomeResponse;
import com.spendkaro.income.dto.UpdateIncomeRequest;
import com.spendkaro.income.entity.Income;
import com.spendkaro.income.mapper.IncomeMapper;
import com.spendkaro.income.repository.IncomeRepository;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class IncomeService {

    private final UserRepository userRepository;
    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;
    private final BalanceService balanceService;

    @Transactional
    public IncomeResponse createIncome(CreateIncomeRequest request, String email) {
        User user = getUser(email);

        Income income = incomeMapper.toEntity(request);
        income.setUser(user);
        incomeRepository.save(income);

        return incomeMapper.toResponse(income);
    }

    @Transactional(readOnly = true)
    public Page<IncomeResponse> getAllIncomes(String email, Pageable pageable) {
        return incomeRepository.findAllByUser_Email(email, pageable).map(incomeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public IncomeResponse getIncomeById(Long incomeId, String email) {
        Income income = getIncome(incomeId, email);
        return incomeMapper.toResponse(income);
    }

    @Transactional
    public IncomeResponse updateIncomeById(Long incomeId, UpdateIncomeRequest request, String email) {
        User user = getUser(email);
        Income income = getIncome(incomeId, email);

        validateIncomeReduction(income, request.amount(), user.getId());

        income.setSource(request.source());
        income.setAmount(request.amount());
        income.setCategory(request.category());
        income.setDescription(request.description());
        income.setIncomeDate(request.incomeDate());

        return incomeMapper.toResponse(income);
    }

    private void validateIncomeReduction(Income income, BigDecimal amount, Long id) {
        if (income.getAmount().compareTo(amount) > 0) {
            BigDecimal decreasedAmount = income.getAmount().subtract(amount);
            BigDecimal availableBalance = balanceService.getAvailableBalance(id);
            if (decreasedAmount.compareTo(availableBalance) > 0) {
                throw new ResourceUpdateException("Income amount cannot be reduced because it would affect the existing resources.");
            }
        }
    }

    @Transactional
    public void deleteIncomeById(Long incomeId, String email) {
        User user = getUser(email);
        Income income = getIncome(incomeId, email);

        BigDecimal availableBalance = balanceService.getAvailableBalance(user.getId());
        if (availableBalance.compareTo(income.getAmount()) < 0) {
            throw new ResourceDeleteException("Income amount cannot be deleted because it would affect the existing resources.");
        }

        incomeRepository.delete(income);
    }

    private User getUser(String email) {
        return userRepository.findByEmailForUpdate(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Income getIncome(Long incomeId, String email) {
        return incomeRepository.findByIdAndUser_Email(incomeId, email).orElseThrow(() -> new ResourceNotFoundException("Income not found"));
    }

}
