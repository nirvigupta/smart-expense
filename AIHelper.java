package com.expensetracker.util;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AIHelper {
    public String getBudgetSuggestion(Double income, Map<String, Double> categoryTotals) {
        double totalExpense = categoryTotals.values().stream().mapToDouble(Double::doubleValue).sum();
        if (income == null || income == 0) return "Set your monthly income in profile to get suggestions.";

        if (totalExpense > 0.9 * income)
            return "⚠️ You're spending too much — try to save at least 10% of income.";

        double food = categoryTotals.getOrDefault("Food", 0.0);
        double entertainment = categoryTotals.getOrDefault("Entertainment", 0.0);

        if (food > 0.3 * totalExpense)
            return "🍔 Food constitutes a large portion of your spend. Try reducing eating out.";
        if (entertainment > 0.2 * totalExpense)
            return "🎮 Entertainment is high. Consider cutting subscriptions or outings.";

        return "✅ Your spending looks balanced this month.";
    }
}
