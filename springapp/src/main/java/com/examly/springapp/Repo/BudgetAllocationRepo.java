package com.examly.springapp.Repo;

import com.examly.springapp.Entity.BudgetAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetAllocationRepo extends JpaRepository<BudgetAllocationEntity, Long> {}
