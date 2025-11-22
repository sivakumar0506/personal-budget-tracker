package com.examly.springapp.Service;

import com.examly.springapp.Entity.BudgetEntity;
import com.examly.springapp.Repo.BudgetRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepo repo;

    public List<BudgetEntity> getAll() { return repo.findAll(); }
    public BudgetEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public BudgetEntity add(BudgetEntity b) { return repo.save(b); }
    public BudgetEntity update(Long id, BudgetEntity b) {
        return repo.findById(id).map(existing -> {
            existing.setBudgetName(b.getBudgetName());
            existing.setTotalAmount(b.getTotalAmount());
            existing.setPeriod(b.getPeriod());
            existing.setStartDate(b.getStartDate());
            existing.setEndDate(b.getEndDate());
            existing.setIsActive(b.getIsActive());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Budget not found"));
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
