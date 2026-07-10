package com.nit.ExpenseServices.service;

import com.nit.ExpenseServices.dto.CategoryDto;
import com.nit.ExpenseServices.entities.Category;
import com.nit.ExpenseServices.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryDto> getCategories(String userId) {
        return categoryRepository.findByUserId(userId).stream()
                .map(c -> CategoryDto.builder().name(c.getName()).userId(c.getUserId()).build())
                .collect(Collectors.toList());
    }

    public boolean createCategory(CategoryDto categoryDto) {
        try {
            Optional<Category> existing = categoryRepository.findByUserIdAndName(categoryDto.getUserId(), categoryDto.getName());
            if (existing.isPresent()) {
                return false; // Already exists
            }
            Category category = new Category();
            category.setName(categoryDto.getName());
            category.setUserId(categoryDto.getUserId());
            categoryRepository.save(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
