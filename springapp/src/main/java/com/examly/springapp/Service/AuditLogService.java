package com.examly.springapp.Service;

import com.examly.springapp.Entity.AuditLogEntity;
import com.examly.springapp.Repo.AuditLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepo repo;

    public List<AuditLogEntity> getAll() { return repo.findAll(); }
    public AuditLogEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public AuditLogEntity add(AuditLogEntity a) { return repo.save(a); }
    public AuditLogEntity update(Long id, AuditLogEntity a) {
        return repo.findById(id).map(existing -> {
            existing.setAction(a.getAction());
            existing.setEntityType(a.getEntityType());
            existing.setEntityId(a.getEntityId());
            existing.setOldValue(a.getOldValue());
            existing.setNewValue(a.getNewValue());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("AuditLog not found"));
    }
    public String delete(Long id) 
    {
        if (repo.existsById(id))
        {
            repo.deleteById(id);
            return "deleted successfully "+id;
        }
        else
        {
            return "user not found";
        }
    }
}
