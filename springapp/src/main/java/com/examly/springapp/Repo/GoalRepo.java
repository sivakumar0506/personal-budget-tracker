package com.examly.springapp.Repo;

import com.examly.springapp.Entity.GoalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalRepo extends JpaRepository<GoalEntity, Long> {}
