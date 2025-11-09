package com.expensetracker.service;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public List<Expense> findByUserEmail(String email) {
        return expenseRepository.findByUserEmail(email);
    }

    public void save(Expense expense) {
        expenseRepository.save(expense);
    }

    public Optional<Expense> findById(Long id) {
        return expenseRepository.findById(id);
    }

    public void deleteById(Long id) {
        expenseRepository.deleteById(id);
    }

    public double totalExpense(String email, LocalDate start, LocalDate end) {
        List<Expense> list = expenseRepository.findByUserEmailAndDateBetween(email, start, end);
        return list.stream().mapToDouble(Expense::getAmount).sum();
    }

    public Map<String, Double> categoryTotals(String email, LocalDate start, LocalDate end) {
        List<Expense> list = expenseRepository.findByUserEmailAndDateBetween(email, start, end);
        return list.stream()
                .collect(Collectors.groupingBy(Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)));
    }
}

