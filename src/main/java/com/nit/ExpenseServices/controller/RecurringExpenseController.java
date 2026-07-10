package com.nit.ExpenseServices.controller;

import com.nit.ExpenseServices.dto.RecurringExpenseDto;
import com.nit.ExpenseServices.service.RecurringExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RecurringExpenseController {

    @Autowired
    private RecurringExpenseService recurringExpenseService;

    @GetMapping("/expense/v1/recurring")
    public ResponseEntity<List<RecurringExpenseDto>> getRecurringExpenses(@RequestParam("userId") String userId) {
        try {
            List<RecurringExpenseDto> expenses = recurringExpenseService.getRecurringExpenses(userId);
            return new ResponseEntity<>(expenses, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/expense/v1/recurring")
    public ResponseEntity<String> saveRecurringExpense(@RequestBody RecurringExpenseDto dto) {
        boolean success = recurringExpenseService.createRecurringExpense(dto);
        if (success) {
            return new ResponseEntity<>("Recurring expense saved successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to save recurring expense", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/expense/v1/recurring/{id}")
    public ResponseEntity<String> deleteRecurringExpense(@PathVariable("id") Long id) {
        boolean success = recurringExpenseService.deleteRecurringExpense(id);
        if (success) {
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete", HttpStatus.BAD_REQUEST);
        }
    }
}
