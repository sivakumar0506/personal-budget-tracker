package com.examly.springapp.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false, length=50)
    private String username;

    @Column(unique=true, nullable=false, length=100)
    private String email;

    @Column(nullable=false)
    private String passwordHash;

    private String firstName;
    private String lastName;
    private String phoneNumber;

    private Boolean twoFactorEnabled = false;
    private LocalDateTime createdDate = LocalDateTime.now();
    private LocalDateTime lastLogin;
    private Boolean isActive = true;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role { PRIMARY_USER, FAMILY_MEMBER, FINANCIAL_ADVISOR, DEPENDENT_USER }
}
