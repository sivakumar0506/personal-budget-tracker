package com.examly.springapp.Repo;

import com.examly.springapp.Entity.TransactionEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepo extends JpaRepository<TransactionEntity, Long> {

    List<TransactionEntity> findByUserId(Long id);
}
