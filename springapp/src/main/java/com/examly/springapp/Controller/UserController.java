package com.examly.springapp.Controller;

import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping
    public List<UserEntity> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public UserEntity getById(@PathVariable Long id) {
        return service.getById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public UserEntity add(@RequestBody UserEntity user) { return service.add(user); }

    @PutMapping("/{id}")
    public UserEntity update(@PathVariable Long id, @RequestBody UserEntity user) {
        return service.update(id, user);
    }

    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }

    @PostMapping("/signup")
    public Object signup(@RequestBody UserEntity user) {
        return service.signup(user);
    }


    @PostMapping("/login")
    public Object login(@RequestBody UserEntity loginUser) {
        return service.login(loginUser.getEmail(), loginUser.getPasswordHash());
    }

}
