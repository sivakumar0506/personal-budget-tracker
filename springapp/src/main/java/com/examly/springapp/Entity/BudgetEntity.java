package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name="budgets")
public class BudgetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id")
    private UserEntity user;

    private String budgetName;
    private Double totalAmount;
    private String period;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive = true;
}
