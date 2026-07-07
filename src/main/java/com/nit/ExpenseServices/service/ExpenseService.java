package com.nit.ExpenseServices.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.ExpenseServices.dto.ExpenseDto;
import com.nit.ExpenseServices.entities.Expense;
import com.nit.ExpenseServices.repository.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ExpenseService {

    private ExpenseRepository expenseRepository;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public boolean createExpense(ExpenseDto expenseDto) {
        setCurrency(expenseDto);
        try{
            Expense expense = new Expense();
            expense.setExternalId(expenseDto.getExternalId());
            expense.setAmount(expenseDto.getAmount());
            expense.setUserId(expenseDto.getUserId());
            expense.setMerchant(expenseDto.getMerchant());
            expense.setCurrency(expenseDto.getCurrency());
            expense.setCategory(expenseDto.getCategory());
            expense.setCreatedAt(expenseDto.getCreatedAt());
            
            expenseRepository.save(expense);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @org.springframework.transaction.annotation.Transactional
    public boolean updateExpense(ExpenseDto expenseDto) {
        Optional<Expense> expenseFoundOpt = expenseRepository.findByUserIdAndExternalId(expenseDto.getUserId(), expenseDto.getExternalId());
        if(expenseFoundOpt.isEmpty()){
            return false;
        }
        Expense expense = expenseFoundOpt.get();
        expense.setCurrency(Strings.isNotBlank(expenseDto.getCurrency()) ? expenseDto.getCurrency() : expense.getCurrency());
        expense.setMerchant(Strings.isNotBlank(expenseDto.getMerchant()) ? expenseDto.getMerchant() : expense.getMerchant());
        expense.setCategory(Strings.isNotBlank(expenseDto.getCategory()) ? expenseDto.getCategory() : expense.getCategory());
        expense.setAmount(Objects.nonNull(expenseDto.getAmount()) ? expenseDto.getAmount() : expense.getAmount());
        
        expenseRepository.save(expense);
        return true;
    }

    @org.springframework.transaction.annotation.Transactional
    public boolean deleteExpense(String userId, String externalId) {
        Optional<Expense> expenseFoundOpt = expenseRepository.findByUserIdAndExternalId(userId, externalId);
        if(expenseFoundOpt.isEmpty()){
            return false;
        }
        expenseRepository.deleteByUserIdAndExternalId(userId, externalId);
        return true;
    }
    public List<ExpenseDto> getExpenses(String userId) {
        List<Expense> expenses = expenseRepository.findByUserId(userId);
        return expenses.stream().map(e -> ExpenseDto.builder()
                .externalId(e.getExternalId())
                .userId(e.getUserId())
                .amount(e.getAmount())
                .merchant(e.getMerchant())
                .currency(e.getCurrency())
                .category(e.getCategory())
                .createdAt(e.getCreatedAt())
                .build()).collect(java.util.stream.Collectors.toList());
    }
    private void setCurrency(ExpenseDto expenseDto){
        if(Objects.isNull (expenseDto.getCurrency())){
            expenseDto.setCurrency ("inr");
        }
    }
}
