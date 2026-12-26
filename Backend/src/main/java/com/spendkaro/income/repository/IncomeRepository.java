package com.spendkaro.income.repository;

import com.spendkaro.income.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    List<Income> findAllByUserIdOrderByIncomeDateDesc(Long id);
}
