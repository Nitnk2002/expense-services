package com.nit.ExpenseServices.service;

import com.nit.ExpenseServices.dto.RecurringExpenseDto;
import com.nit.ExpenseServices.entities.Expense;
import com.nit.ExpenseServices.entities.RecurringExpense;
import com.nit.ExpenseServices.repository.ExpenseRepository;
import com.nit.ExpenseServices.repository.RecurringExpenseRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class RecurringExpenseService {

    @Autowired
    private RecurringExpenseRepository recurringExpenseRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    public List<RecurringExpenseDto> getRecurringExpenses(String userId) {
        return recurringExpenseRepository.findByUserId(userId).stream()
                .map(r -> RecurringExpenseDto.builder()
                        .id(r.getId())
                        .userId(r.getUserId())
                        .merchant(r.getMerchant())
                        .amount(r.getAmount())
                        .category(r.getCategory())
                        .frequency(r.getFrequency())
                        .nextDueDate(r.getNextDueDate())
                        .build())
                .collect(Collectors.toList());
    }

    public boolean createRecurringExpense(RecurringExpenseDto dto) {
        try {
            RecurringExpense r = new RecurringExpense();
            r.setUserId(dto.getUserId());
            r.setMerchant(dto.getMerchant());
            r.setAmount(dto.getAmount());
            r.setCategory(dto.getCategory());
            r.setFrequency(dto.getFrequency() != null ? dto.getFrequency() : "MONTHLY");
            r.setNextDueDate(dto.getNextDueDate());
            recurringExpenseRepository.save(r);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteRecurringExpense(Long id) {
        try {
            recurringExpenseRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Runs every day at 1:00 AM
    @Scheduled(cron = "0 0 1 * * ?")
    public void processDueRecurringExpenses() {
        Date today = new Date();
        List<RecurringExpense> dueExpenses = recurringExpenseRepository.findByNextDueDateBeforeOrNextDueDate(today, today);

        for (RecurringExpense r : dueExpenses) {
            // Create a new expense entry
            Expense newExpense = new Expense();
            newExpense.setUserId(r.getUserId());
            newExpense.setAmount(String.valueOf(r.getAmount()));
            newExpense.setMerchant(r.getMerchant());
            newExpense.setCategory(r.getCategory());
            newExpense.setCurrency("INR"); // Assuming default currency
            newExpense.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            
            expenseRepository.save(newExpense);

            // Update next due date (Assuming MONTHLY for now)
            Calendar cal = Calendar.getInstance();
            cal.setTime(r.getNextDueDate());
            cal.add(Calendar.MONTH, 1);
            r.setNextDueDate(cal.getTime());

            recurringExpenseRepository.save(r);
        }
    }
}
