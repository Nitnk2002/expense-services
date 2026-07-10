package com.nit.ExpenseServices.controller;

import com.nit.ExpenseServices.dto.CategoryDto;
import com.nit.ExpenseServices.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/expense/v1/categories")
    public ResponseEntity<List<CategoryDto>> getCategories(@RequestParam("userId") String userId) {
        try {
            List<CategoryDto> categories = categoryService.getCategories(userId);
            return new ResponseEntity<>(categories, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/expense/v1/categories")
    public ResponseEntity<String> addCategory(@RequestBody CategoryDto categoryDto) {
        boolean success = categoryService.createCategory(categoryDto);
        if (success) {
            return new ResponseEntity<>("Category created successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to create category or it already exists", HttpStatus.BAD_REQUEST);
        }
    }
}
