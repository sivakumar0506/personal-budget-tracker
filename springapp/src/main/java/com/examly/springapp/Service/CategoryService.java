package com.examly.springapp.Service;

import com.examly.springapp.Entity.CategoryEntity;
import com.examly.springapp.Repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo repo;

    public List<CategoryEntity> getAll() { return repo.findAll(); }
    public CategoryEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public CategoryEntity add(CategoryEntity c) { return repo.save(c); }
    public CategoryEntity update(Long id, CategoryEntity c) {
        return repo.findById(id).map(existing -> {
            existing.setCategoryName(c.getCategoryName());
            existing.setCategoryType(c.getCategoryType());
            existing.setBudgetLimit(c.getBudgetLimit());
            existing.setIsActive(c.getIsActive());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Category not found"));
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
