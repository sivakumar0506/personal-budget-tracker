package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="budget_allocations")
public class BudgetAllocationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="budget_id", nullable=false)
    private BudgetEntity budget;

    @ManyToOne @JoinColumn(name="category_id", nullable=false)
    private CategoryEntity category;

    private Double allocatedAmount;
    private Double spentAmount;
    private Double remainingAmount;
}
