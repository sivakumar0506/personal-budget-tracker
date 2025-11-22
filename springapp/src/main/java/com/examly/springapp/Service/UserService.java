package com.examly.springapp.Service;

import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Repo.UserRepo;
import com.examly.springapp.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService 
{
    @Autowired
    private UserRepo repo;

    public List<UserEntity> getAll() 
    {
        return repo.findAll(); 
    }

    public Optional<UserEntity> getById(Long id) 
    { 
        return repo.findById(id); 
    }

    public UserEntity add(UserEntity user) 
    {
        return repo.save(user); 
    }

    public UserEntity update(Long id, UserEntity user) 
    {
        return repo.findById(id).map(existing -> {
            existing.setUsername(user.getUsername());
            existing.setEmail(user.getEmail());
            existing.setPasswordHash(user.getPasswordHash());
            existing.setFirstName(user.getFirstName());
            existing.setLastName(user.getLastName());
            existing.setPhoneNumber(user.getPhoneNumber());
            existing.setRole(user.getRole());
            existing.setIsActive(user.getIsActive());

            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("User not found"));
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

    // public Map<String,Object> login(String email,String password)
    // {
    //     Optional<UserEntity> userOpt=repo.findByEmail(email);
    //     if(userOpt.isEmpty())
    //     {
    //         Map<String,Object> res=new HashMap<>();
    //         res.put("status","User not found");
    //         return res;
    //     }
    //     UserEntity user=userOpt.get();
    //     if(user.getPasswordHash().equals(password))
    //     {
    //         Map<String,Object> res=new HashMap<>();
    //         res.put("status","Login Success");
    //         res.put("user",user);
    //         res.put("token","toekn");
    //         return res ;
    //     }
    //     else
    //     {
    //          Map<String,Object> res=new HashMap<>();
    //         res.put("status","Invalid password");
    //         return res;
    //     }
    // }

    @Autowired
    private JwtUtil jwtUtil;

    public Map<String,Object> signup(UserEntity user) {
        UserEntity savedUser = repo.save(user);
        System.out.println("not yet");
        String token = jwtUtil.generateToken(savedUser.getUsername());
        
        return Map.of(
            "status", "Signup Success",
            "user", savedUser,
            "token", token
        );

        
    }

    public Map<String,Object> login(String email, String password) {
        Optional<UserEntity> userOpt = repo.findByEmail(email);

        if (userOpt.isEmpty()) {
            return Map.of("status", "User not found");
        }

        UserEntity user = userOpt.get();
        if (user.getPasswordHash().equals(password)) { // ⚠️ Later: hash with BCrypt
            String token = jwtUtil.generateToken(user.getEmail());
            return Map.of(
                "status", "Login Success",
                "user", user,
                "token", token
            );
        }
        return Map.of("status", "Invalid password");
    }

}
