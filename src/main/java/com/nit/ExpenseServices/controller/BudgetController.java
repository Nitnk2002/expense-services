package com.nit.ExpenseServices.controller;

import com.nit.ExpenseServices.dto.BudgetDto;
import com.nit.ExpenseServices.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @GetMapping("/expense/v1/budgets")
    public ResponseEntity<List<BudgetDto>> getBudgets(@RequestParam("userId") String userId) {
        try {
            List<BudgetDto> budgets = budgetService.getBudgets(userId);
            return new ResponseEntity<>(budgets, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/expense/v1/budgets")
    public ResponseEntity<String> saveBudget(@RequestBody BudgetDto budgetDto) {
        boolean success = budgetService.createOrUpdateBudget(budgetDto);
        if (success) {
            return new ResponseEntity<>("Budget saved successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to save budget", HttpStatus.BAD_REQUEST);
        }
    }
}
