package com.nit.ExpenseServices.controller;

import com.nit.ExpenseServices.dto.ExpenseDto;
import com.nit.ExpenseServices.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService expenseService;
    @Autowired
    ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }
    
    @PostMapping("/expense/v1/")
    public ResponseEntity<String> addExpense(@RequestBody ExpenseDto expenseDto) {
        boolean success = expenseService.createExpense(expenseDto);
        if (success) {
            return new ResponseEntity<>("Expense created successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to create expense", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/expense/v1/")
    public ResponseEntity<List<ExpenseDto>> getExpenses(@RequestParam("userId") String userId) {
        try {
            List<ExpenseDto> expenses = expenseService.getExpenses(userId);
            return new ResponseEntity<>(expenses, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @org.springframework.web.bind.annotation.PutMapping("/expense/v1/{externalId}")
    public ResponseEntity<String> updateExpense(@org.springframework.web.bind.annotation.PathVariable("externalId") String externalId, @RequestBody ExpenseDto expenseDto) {
        expenseDto.setExternalId(externalId);
        boolean success = expenseService.updateExpense(expenseDto);
        if (success) {
            return new ResponseEntity<>("Expense updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Expense not found or update failed", HttpStatus.BAD_REQUEST);
        }
    }

    @org.springframework.web.bind.annotation.DeleteMapping("/expense/v1/{externalId}")
    public ResponseEntity<String> deleteExpense(@org.springframework.web.bind.annotation.PathVariable("externalId") String externalId, @RequestParam("userId") String userId) {
        boolean success = expenseService.deleteExpense(userId, externalId);
        if (success) {
            return new ResponseEntity<>("Expense deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Expense not found or delete failed", HttpStatus.BAD_REQUEST);
        }
    }
}
