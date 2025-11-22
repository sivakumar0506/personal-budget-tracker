package com.examly.springapp.Controller;

import com.examly.springapp.Entity.BudgetAllocationEntity;
import com.examly.springapp.Service.BudgetAllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/budget-allocations")
public class BudgetAllocationsController {

    @Autowired
    private BudgetAllocationService service;

    @GetMapping public List<BudgetAllocationEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public BudgetAllocationEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public BudgetAllocationEntity add(@RequestBody BudgetAllocationEntity b) { return service.add(b); }
    @PutMapping("/{id}") public BudgetAllocationEntity update(@PathVariable Long id, @RequestBody BudgetAllocationEntity b) { return service.update(id, b); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
