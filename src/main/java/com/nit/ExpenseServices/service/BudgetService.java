package com.nit.ExpenseServices.service;

import com.nit.ExpenseServices.dto.BudgetDto;
import com.nit.ExpenseServices.entities.Budget;
import com.nit.ExpenseServices.repository.BudgetRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public List<BudgetDto> getBudgets(String userId) {
        return budgetRepository.findByUserId(userId).stream()
                .map(b -> BudgetDto.builder()
                        .categoryName(b.getCategoryName())
                        .amountLimit(b.getAmountLimit())
                        .userId(b.getUserId())
                        .build())
                .collect(Collectors.toList());
    }

    public boolean createOrUpdateBudget(BudgetDto budgetDto) {
        try {
            Optional<Budget> existing = budgetRepository.findByUserIdAndCategoryName(budgetDto.getUserId(), budgetDto.getCategoryName());
            Budget budget;
            if (existing.isPresent()) {
                budget = existing.get();
                budget.setAmountLimit(budgetDto.getAmountLimit());
            } else {
                budget = new Budget();
                budget.setUserId(budgetDto.getUserId());
                budget.setCategoryName(budgetDto.getCategoryName());
                budget.setAmountLimit(budgetDto.getAmountLimit());
            }
            budgetRepository.save(budget);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
