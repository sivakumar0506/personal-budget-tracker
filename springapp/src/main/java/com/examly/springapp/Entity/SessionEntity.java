package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="sessions")
public class SessionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id", nullable=false)
    private UserEntity user;

    private String sessionToken;
    private LocalDateTime createdDate = LocalDateTime.now();
    private LocalDateTime expiryDate;
    private Boolean isActive = true;
}
