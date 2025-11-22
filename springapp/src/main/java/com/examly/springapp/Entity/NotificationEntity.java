package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="notifications")
public class NotificationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id", nullable=false)
    private UserEntity user;

    private String title;
    private String message;
    private String type;
    private Boolean isRead = false;
    private LocalDateTime createdDate = LocalDateTime.now();
    private String priority;
}
