package com.examly.springapp.Controller;

import com.examly.springapp.Entity.AuditLogEntity;
import com.examly.springapp.Service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogsController {

    @Autowired
    private AuditLogService service;

    @GetMapping public List<AuditLogEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public AuditLogEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public AuditLogEntity add(@RequestBody AuditLogEntity a) { return service.add(a); }
    @PutMapping("/{id}") public AuditLogEntity update(@PathVariable Long id, @RequestBody AuditLogEntity a) { return service.update(id, a); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }}
