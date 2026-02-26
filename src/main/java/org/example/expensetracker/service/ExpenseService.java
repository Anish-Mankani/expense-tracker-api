package org.example.expensetracker.service;

import org.example.expensetracker.model.Expense;
import org.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

        public Expense addExpense(Expense expense){
            return expenseRepository.save(expense);
        }

        public List<Expense> getAllExpenses() {
            return expenseRepository.findAll();
        }

        public Expense getExpenseById(Long id) {
            return expenseRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Expense not found with id:"  + id));

        }

        public Double calculateTotalExpense() {
            List<Expense> list = expenseRepository.findAll();

            double total = 0.0;

            for(Expense e : list){
                total = total + e.getAmount();
            }
            return total;

        }

        public Expense deleteExpenseById(Long id) {
            Expense expense = expenseRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Expense not found with id: " + id));
            expenseRepository.delete(expense);
            return expense;
        }
    }

