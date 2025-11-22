package com.examly.springapp.Controller;

import com.examly.springapp.Entity.SessionEntity;
import com.examly.springapp.Service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionsController {

    @Autowired
    private SessionService service;

    @GetMapping public List<SessionEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public SessionEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public SessionEntity add(@RequestBody SessionEntity s) { return service.add(s); }
    @PutMapping("/{id}") public SessionEntity update(@PathVariable Long id, @RequestBody SessionEntity s) { return service.update(id, s); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
