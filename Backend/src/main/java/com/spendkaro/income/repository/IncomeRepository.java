package com.spendkaro.income.repository;

import com.spendkaro.income.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    Optional<Income> findByIdAndUser_Email(Long incomeId, String email);

    List<Income> findAllByUserIdOrderByIncomeDateDesc(Long id);

    @Query("""
                SELECT COALESCE(SUM(i.amount), 0)
                FROM Income i WHERE i.user.id = :userId
            """)
    BigDecimal getTotalIncomesByUserId(@Param("userId") Long userId);

    long deleteByIdAndUser_Email(Long incomeId, String email);
}
