package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name="goals")
public class GoalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id", nullable=false)
    private UserEntity user;

    private String goalName;
    private String goalType;
    private Double targetAmount;
    private Double currentAmount;
    private LocalDate targetDate;
    private Boolean isAchieved = false;
}
