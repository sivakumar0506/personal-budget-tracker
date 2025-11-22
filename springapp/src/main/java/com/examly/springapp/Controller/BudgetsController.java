package com.examly.springapp.Controller;

import com.examly.springapp.Entity.BudgetEntity;
import com.examly.springapp.Service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetsController {

    @Autowired
    private BudgetService service;

    @GetMapping public List<BudgetEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public BudgetEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public BudgetEntity add(@RequestBody BudgetEntity b) { return service.add(b); }
    @PutMapping("/{id}") public BudgetEntity update(@PathVariable Long id, @RequestBody BudgetEntity b) { return service.update(id, b); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
