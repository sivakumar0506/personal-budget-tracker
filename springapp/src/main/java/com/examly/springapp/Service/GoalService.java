package com.examly.springapp.Service;

import com.examly.springapp.Entity.GoalEntity;
import com.examly.springapp.Repo.GoalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepo repo;

    public List<GoalEntity> getAll() { return repo.findAll(); }
    public GoalEntity getById(Long id) { return repo.findById(id).orElseThrow(); }
    public GoalEntity add(GoalEntity g) { return repo.save(g); }
    public GoalEntity update(Long id, GoalEntity g) {
        return repo.findById(id).map(existing -> {
            existing.setGoalName(g.getGoalName());
            existing.setGoalType(g.getGoalType());
            existing.setTargetAmount(g.getTargetAmount());
            existing.setCurrentAmount(g.getCurrentAmount());
            existing.setTargetDate(g.getTargetDate());
            existing.setIsAchieved(g.getIsAchieved());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Goal not found"));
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
    public List<GoalEntity> getGoalsByUser(Long userId) {
    return repo.findAll()
               .stream()
               .filter(goal -> goal.getUser().getId().equals(userId))
               .toList();
    }

}
