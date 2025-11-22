package com.examly.springapp.Repo;

import com.examly.springapp.Entity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepo extends JpaRepository<SessionEntity, Long> {}
