package com.examly.springapp.Controller;

import com.examly.springapp.Entity.TransactionEntity;
import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Repo.UserRepo;
import com.examly.springapp.Service.TransactionService;
import com.examly.springapp.security.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionsController {

    @Autowired
    private TransactionService service;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepo userRepo;

    // ✅ Get all transactions for logged-in user
    @GetMapping
    public List<TransactionEntity> getAll(HttpServletRequest request) {
        String email = jwtUtil.extractUsernameFromRequest(request);
        UserEntity user = userRepo.findByEmail(email).orElseThrow();
        return service.getByUser(user.getId());
    }

    // ✅ Add transaction for logged-in user
    @PostMapping
    public TransactionEntity add(@RequestBody TransactionEntity tx, HttpServletRequest request) {
        String email = jwtUtil.extractUsernameFromRequest(request);
        UserEntity user = userRepo.findByEmail(email).orElseThrow();
        tx.setUserId(user.getId());
        return service.add(tx);
    }

    @GetMapping("/{id}")
    public TransactionEntity getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public TransactionEntity update(@PathVariable Long id, @RequestBody TransactionEntity tx) {
        return service.update(id, tx);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
