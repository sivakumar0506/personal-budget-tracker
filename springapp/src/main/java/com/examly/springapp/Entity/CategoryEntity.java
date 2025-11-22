package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="categories")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id")
    private UserEntity user;

    private String categoryName;
    private String categoryType;
    private Double budgetLimit;
    private Boolean isActive = true;
}
