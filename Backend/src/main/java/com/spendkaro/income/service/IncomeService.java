package com.spendkaro.income.service;

import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.income.dto.CreateIncomeRequest;
import com.spendkaro.income.dto.IncomeResponse;
import com.spendkaro.income.dto.UpdateIncomeRequest;
import com.spendkaro.income.entity.Income;
import com.spendkaro.income.mapper.IncomeMapper;
import com.spendkaro.income.repository.IncomeRepository;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IncomeService {

    private final UserRepository userRepository;
    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;

    @Transactional
    public IncomeResponse createIncome(CreateIncomeRequest request, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Income income = incomeMapper.toEntity(request);
        income.setUser(user);
        incomeRepository.save(income);

        return incomeMapper.toResponse(income);
    }

    @Transactional(readOnly = true)
    public List<IncomeResponse> getAllIncomes(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<Income> incomes = incomeRepository.findAllByUserIdOrderByIncomeDateDesc(user.getId());
        return incomeMapper.toResponse(incomes);
    }

    @Transactional(readOnly = true)
    public IncomeResponse getIncomeById(Long incomeId, String email) {
        Income income = incomeRepository.findByIdAndUser_Email(incomeId, email).orElseThrow(() -> new ResourceNotFoundException("Income not found"));
        return incomeMapper.toResponse(income);
    }

    @Transactional
    public IncomeResponse updateIncomeById(Long incomeId, UpdateIncomeRequest request, String email) {
        Income income = incomeRepository.findByIdAndUser_Email(incomeId, email).orElseThrow(() -> new ResourceNotFoundException("Income not found"));

        income.setSource(request.source());
        income.setAmount(request.amount());
        income.setCategory(request.category());
        income.setDescription(request.description());
        income.setIncomeDate(request.incomeDate());

        return incomeMapper.toResponse(income);
    }

    @Transactional
    public void deleteIncomeById(Long incomeId, String email) {
        long deletedCount = incomeRepository.deleteByIdAndUser_Email(incomeId, email);
        if (deletedCount == 0) {
            throw new ResourceNotFoundException("Income not found");
        }
    }

}
