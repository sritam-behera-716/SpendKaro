package com.spendkaro.income.entity;

import com.spendkaro.common.entity.BaseEntity;
import com.spendkaro.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(
        name = "incomes",
        indexes = {
                @Index(
                        name = "idx_user_income_date",
                        columnList = "user_id, income_date"
                ),
                @Index(
                        name = "idx_user_income_category",
                        columnList = "user_id, category"
                )
        }
)
public class Income extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_incomes_user") ,nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "source", length = 100, nullable = false)
    private String source;

    @Column(name = "amount", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", length = 45, nullable = false)
    private IncomeCategory category;

    @Column(name = "description")
    private String description;

    @Column(name = "income_date", nullable = false)
    private LocalDate incomeDate;

}
