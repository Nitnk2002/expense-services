package com.nit.ExpenseServices.controller;

import com.nit.ExpenseServices.dto.ExpenseDto;
import com.nit.ExpenseServices.service.ExpenseService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService expenseService;
    @Autowired
    ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }
    @GetMapping("/expense/v1/")
    public ResponseEntity<List<ExpenseDto>> getExpenses(@PathParam ("userId") String userId) {
        try {
            List<ExpenseDto> expenses = expenseService.getExpenses (userId);
            return new ResponseEntity<> (expenses, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<> (null, HttpStatus.NOT_FOUND);
        }

    }
}
