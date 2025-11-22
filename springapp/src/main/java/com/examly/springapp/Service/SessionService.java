package com.examly.springapp.Service;

import com.examly.springapp.Entity.SessionEntity;
import com.examly.springapp.Repo.SessionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SessionService {

    @Autowired
    private SessionRepo repo;

    public List<SessionEntity> getAll() { return repo.findAll(); }
    public SessionEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public SessionEntity add(SessionEntity s) { return repo.save(s); }
    public SessionEntity update(Long id, SessionEntity s) {
        return repo.findById(id).map(existing -> {
            existing.setSessionToken(s.getSessionToken());
            existing.setExpiryDate(s.getExpiryDate());
            existing.setIsActive(s.getIsActive());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Session not found"));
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
