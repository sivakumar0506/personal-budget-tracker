package com.examly.springapp.Controller;

import com.examly.springapp.Entity.NotificationEntity;
import com.examly.springapp.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationsController {

    @Autowired
    private NotificationService service;

    @GetMapping public List<NotificationEntity> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public NotificationEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public NotificationEntity add(@RequestBody NotificationEntity n) { return service.add(n); }
    @PutMapping("/{id}") public NotificationEntity update(@PathVariable Long id, @RequestBody NotificationEntity n) { return service.update(id, n); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
