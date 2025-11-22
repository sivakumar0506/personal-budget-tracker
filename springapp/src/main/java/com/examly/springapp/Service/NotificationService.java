package com.examly.springapp.Service;

import com.examly.springapp.Entity.NotificationEntity;
import com.examly.springapp.Repo.NotificationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepo repo;

    public List<NotificationEntity> getAll() { return repo.findAll(); }
    public NotificationEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public NotificationEntity add(NotificationEntity n) { return repo.save(n); }
    public NotificationEntity update(Long id, NotificationEntity n) {
        return repo.findById(id).map(existing -> {
            existing.setTitle(n.getTitle());
            existing.setMessage(n.getMessage());
            existing.setType(n.getType());
            existing.setIsRead(n.getIsRead());
            existing.setPriority(n.getPriority());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Notification not found"));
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
