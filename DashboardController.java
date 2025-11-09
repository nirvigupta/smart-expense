package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private ExpenseRepository expenseRepository;

    // Show dashboard page
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        String userEmail = authentication.getName();  // logged-in user's email

        // fetch user's expenses
        List<Expense> expenses = expenseRepository.findByUserEmail(userEmail);

        model.addAttribute("expense", new Expense());
        model.addAttribute("expenses", expenses);

        return "dashboard";  // dashboard.html
    }

    // Save new expense
    @PostMapping("/add-expense")
    public String addExpense(@ModelAttribute Expense expense, Authentication authentication) {
        expense.setUserEmail(authentication.getName());
        expenseRepository.save(expense);
        return "redirect:/dashboard"; // reload dashboard after save
    }
}
