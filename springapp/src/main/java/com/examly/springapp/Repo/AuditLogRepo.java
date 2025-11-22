package com.examly.springapp.Repo;

import com.examly.springapp.Entity.AuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepo extends JpaRepository<AuditLogEntity, Long> {}
