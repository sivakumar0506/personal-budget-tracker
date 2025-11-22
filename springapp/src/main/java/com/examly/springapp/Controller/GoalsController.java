package com.examly.springapp.Controller;

import com.examly.springapp.Entity.GoalEntity;
import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Repo.UserRepo;
import com.examly.springapp.Service.GoalService;
import com.examly.springapp.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalsController {

    @Autowired
    private GoalService service;

    @Autowired
    private JwtUtil jwtUtil; // Inject JwtUtil

    @Autowired
    private UserRepo userRepo; // Inject UserRepo


    @GetMapping
public List<GoalEntity> getAll(HttpServletRequest request) {
    String username = jwtUtil.extractUsernameFromRequest(request);
    UserEntity user = userRepo.findByEmail(username).orElseThrow(() -> new RuntimeException("User not found with email: " + username));
    return service.getGoalsByUser(user.getId());
}

@PostMapping
public GoalEntity add(@RequestBody GoalEntity goal, HttpServletRequest request) {
    String username = jwtUtil.extractUsernameFromRequest(request);
    UserEntity user = userRepo.findByEmail(username).orElseThrow(() -> new RuntimeException("User not found with email: " + username));
    goal.setUser(user);
    return service.add(goal);
}

    @GetMapping("/{id}") public GoalEntity getById(@PathVariable Long id) { return service.getById(id); }
    @PutMapping("/{id}") public GoalEntity update(@PathVariable Long id, @RequestBody GoalEntity g) { return service.update(id, g); }
    @DeleteMapping("/{id}") 
    public String delete(@PathVariable Long id) 
    { 
        return service.delete(id); 
    }
}
