package com.examly.springapp.Repo;

import com.examly.springapp.Entity.BudgetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepo extends JpaRepository<BudgetEntity, Long> {}
