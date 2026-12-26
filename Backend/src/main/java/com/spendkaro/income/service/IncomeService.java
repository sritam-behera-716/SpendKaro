package com.spendkaro.income.service;

import com.spendkaro.common.exception.resource.ResourceNotFoundException;
import com.spendkaro.income.dto.CreateIncomeRequest;
import com.spendkaro.income.dto.IncomeResponse;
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

        return incomeRepository.findAllByUserIdOrderByIncomeDateDesc(user.getId())
                .stream()
                .map(income -> new IncomeResponse(
                        income.getId(),
                        income.getSource(),
                        income.getAmount(),
                        income.getCategory(),
                        income.getDescription(),
                        income.getIncomeDate()
                )).toList();
    }

    @Transactional(readOnly = true)
    public IncomeResponse getIncomeById(Long incomeId, String email) {
        Income income = incomeRepository.findByIdAndUser_Email(incomeId, email).orElseThrow(() -> new ResourceNotFoundException("Income not found"));
        return incomeMapper.toResponse(income);
    }

}
