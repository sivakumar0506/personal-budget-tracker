package com.examly.springapp.Controller;

import com.examly.springapp.Entity.AccountEntity;
import com.examly.springapp.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountsController {

    @Autowired
    private AccountService service;

    @GetMapping 
    public List<AccountEntity> getAll() 
    { 
        return service.getAll(); 
    }
    @GetMapping("/{id}") 
    public AccountEntity getById(@PathVariable Long id) 
    { 
        return service.getById(id); 
    }
    @PostMapping 
    public AccountEntity add(@RequestBody AccountEntity account) 
    { 
        return service.add(account); 
    }
    @PutMapping("/{id}") 
    public AccountEntity update(@PathVariable Long id, @RequestBody AccountEntity account) 
    { 
        return service.update(id, account); 
    }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
