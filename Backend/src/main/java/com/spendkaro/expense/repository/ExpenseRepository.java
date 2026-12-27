package com.spendkaro.expense.repository;

import com.spendkaro.expense.entity.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    @Query("""
                SELECT COALESCE(SUM(e.amount), 0)
                FROM Expense e WHERE e.user.id = :userId
            """)
    BigDecimal getTotalExpensesByUserId(Long userId);

    Page<Expense> findAllByUser_Email(String email, Pageable pageable);

    Optional<Expense> findByIdAndUser_Email(Long incomeId, String email);

    long deleteByIdAndUser_Email(Long expenseId, String email);
}
