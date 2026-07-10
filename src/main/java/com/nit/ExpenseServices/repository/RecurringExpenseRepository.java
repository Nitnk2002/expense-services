package com.nit.ExpenseServices.repository;

import com.nit.ExpenseServices.entities.RecurringExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface RecurringExpenseRepository extends JpaRepository<RecurringExpense, Long> {
    List<RecurringExpense> findByUserId(String userId);
    List<RecurringExpense> findByNextDueDateBeforeOrNextDueDate(Date date1, Date date2);
}
