package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="accounts")
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id", nullable=false)
    private UserEntity user;

    private String accountName;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private Double balance;
    private String currency;
    private Boolean isActive = true;
    private LocalDateTime createdDate = LocalDateTime.now();

    public enum AccountType { CHECKING, SAVINGS, CREDIT_CARD, INVESTMENT, CASH }
}
