package com.spendkaro.income.repository;

import com.spendkaro.income.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    Optional<Income> findByIdAndUser_Email(Long incomeId, String email);

    List<Income> findAllByUserIdOrderByIncomeDateDesc(Long id);

    long deleteByIdAndUser_Email(Long incomeId, String email);
}
