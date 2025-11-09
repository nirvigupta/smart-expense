package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // Add expense page
    @GetMapping("/add")
    public String addExpenseForm(Model model) {
        model.addAttribute("expense", new Expense());
        return "add-expense";
    }

    // Save new expense
    @PostMapping("/add")
    public String addExpense(@ModelAttribute Expense expense, Authentication authentication) {
        String email = authentication.getName();
        expense.setUserEmail(email);
        expenseService.save(expense);
        return "redirect:/dashboard";
    }

    // List all expenses
    @GetMapping("/list")
    public String listExpenses(Model model, Authentication authentication) {
        String email = authentication.getName();
        List<Expense> list = expenseService.findByUserEmail(email);
        model.addAttribute("expenses", list);
        return "view-expenses";
    }

    // Delete expense
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteById(id);
        return "redirect:/expenses/list";
    }

    // Edit expense
    @GetMapping("/edit/{id}")
    public String editExpense(@PathVariable Long id, Model model) {
        Expense exp = expenseService.findById(id).orElse(new Expense());
        model.addAttribute("expense", exp);
        return "add-expense";
    }
}
