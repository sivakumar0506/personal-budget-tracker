package com.examly.springapp.dto;

import lombok.Data;
import java.util.Map;

@Data
public class SummaryDTO {
    private double totalIncome;
    private double totalExpenses;
    private double remainingBudget;
    private double savingsPercent;
    private Map<String, Double> expensesByCategory; // ✅ category breakdown
}