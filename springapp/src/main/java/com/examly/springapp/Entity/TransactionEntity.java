package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="transactions")
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="account_id")
    private AccountEntity account;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @ManyToOne @JoinColumn(name="category_id")
    private CategoryEntity category;
    private Long userId;
    private String description;
    private LocalDate transactionDate;
    private String paymentMethod;
    private Boolean isRecurring = false;
    private LocalDateTime createdDate = LocalDateTime.now();

    public enum TransactionType { INCOME, EXPENSE, TRANSFER }
}
