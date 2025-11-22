package com.examly.springapp.Controller;

import com.examly.springapp.Entity.TransactionEntity;
import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Repo.TransactionRepo;
import com.examly.springapp.Repo.UserRepo;
import com.examly.springapp.dto.SummaryDTO;
import com.examly.springapp.security.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private TransactionRepo transactionRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/summary")
    public SummaryDTO getSummary(HttpServletRequest request) {
        String email = jwtUtil.extractUsernameFromRequest(request);
        UserEntity userEntity = userRepo.findByEmail(email)
                .orElseThrow();


        List<TransactionEntity> transactions = transactionRepo.findByUserId(userEntity.getId());


        double totalIncome = transactions.stream()
                .filter(t -> t.getTransactionType() == TransactionEntity.TransactionType.INCOME)
                .mapToDouble(TransactionEntity::getAmount)
                .sum();

        double totalExpenses = transactions.stream()
                .filter(t -> t.getTransactionType() == TransactionEntity.TransactionType.EXPENSE)
                .mapToDouble(TransactionEntity::getAmount)
                .sum();

        double remainingBudget = totalIncome - totalExpenses;
        double savingsPercent = totalIncome > 0 ? ((remainingBudget / totalIncome) * 100) : 0;

        Map<String, Double> expensesByCategory = transactions.stream()
                .filter(t -> t.getTransactionType() == TransactionEntity.TransactionType.EXPENSE && t.getCategory() != null)
                .collect(Collectors.groupingBy(
                        t -> t.getCategory().getCategoryName(),
                        Collectors.summingDouble(TransactionEntity::getAmount)
                ));

        SummaryDTO summary = new SummaryDTO();
        summary.setTotalIncome(totalIncome);
        summary.setTotalExpenses(totalExpenses);
        summary.setRemainingBudget(remainingBudget);
        summary.setSavingsPercent(savingsPercent);
        summary.setExpensesByCategory(expensesByCategory);

        return summary;
    }
}
