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
            expenseRepository.save (objectMapper.convertValue (expenseDto, Expense.class));
            return true;
        }catch (Exception e){
            return false;
        }
    }
    public boolean updateExpense(ExpenseDto expenseDto) {
        Optional<Expense> expenseFoundOpt = expenseRepository.findByUserIdAndExternalId (expenseDto.getUserId(), expenseDto.getExternalId());
        if(expenseFoundOpt.isEmpty ()){
            return false;
        }
        Expense expense = expenseFoundOpt.get ();
        expense.setCurrency(Strings.isNotBlank (expenseDto.getCurrency()) ? expenseDto.getCurrency() : expense.getCurrency());
        expense.setMerchant(Strings.isNotBlank (expenseDto.getMerchant()) ? expenseDto.getMerchant() : expense.getMerchant());
        expense.setAmount(Objects.nonNull (expenseDto.getAmount()) ? expenseDto.getAmount() : expense.getAmount());
        return true;
    }
    public List<ExpenseDto> getExpenses(String userId) {
        List<Expense> expenses = expenseRepository.findByUserId(userId);
        return objectMapper.convertValue (expenses, new TypeReference<List<ExpenseDto>> () {});
    }
    private void setCurrency(ExpenseDto expenseDto){
        if(Objects.isNull (expenseDto.getCurrency())){
            expenseDto.setCurrency ("inr");
        }
    }
}
