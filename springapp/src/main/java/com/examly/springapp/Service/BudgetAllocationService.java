package com.examly.springapp.Service;

import com.examly.springapp.Entity.BudgetAllocationEntity;
import com.examly.springapp.Repo.BudgetAllocationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BudgetAllocationService {

    @Autowired
    private BudgetAllocationRepo repo;

    public List<BudgetAllocationEntity> getAll() { return repo.findAll(); }
    public BudgetAllocationEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public BudgetAllocationEntity add(BudgetAllocationEntity b) { return repo.save(b); }
    public BudgetAllocationEntity update(Long id, BudgetAllocationEntity b) {
        return repo.findById(id).map(existing -> {
            existing.setAllocatedAmount(b.getAllocatedAmount());
            existing.setSpentAmount(b.getSpentAmount());
            existing.setRemainingAmount(b.getRemainingAmount());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("BudgetAllocation not found"));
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
