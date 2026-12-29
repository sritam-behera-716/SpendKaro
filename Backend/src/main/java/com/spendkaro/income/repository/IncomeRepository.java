package com.spendkaro.income.repository;

import com.spendkaro.income.entity.Income;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Optional;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    Optional<Income> findByIdAndUser_Email(Long incomeId, String email);

    Page<Income> findAllByUser_Email(String email, Pageable pageable);

    @Query("""
                SELECT COALESCE(SUM(i.amount), 0)
                FROM Income i WHERE i.user.id = :userId
            """)
    BigDecimal getTotalIncomesByUserId(@Param("userId") Long userId);

    @Query("""
                SELECT COALESCE(SUM(i.amount), 0)
                FROM Income i WHERE i.user.id = :userId
            """)
    BigDecimal getTotalIncomesByUserId(@Param("userId") Long userId);

    long deleteByIdAndUser_Email(Long incomeId, String email);
}
