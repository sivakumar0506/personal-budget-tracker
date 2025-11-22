package com.examly.springapp.Controller;

import com.examly.springapp.Entity.CategoryEntity;
import com.examly.springapp.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    @Autowired
    private CategoryService service;

    @GetMapping public List<CategoryEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public CategoryEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public CategoryEntity add(@RequestBody CategoryEntity c) { return service.add(c); }
    @PutMapping("/{id}") public CategoryEntity update(@PathVariable Long id, @RequestBody CategoryEntity c) { return service.update(id, c); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
