package com.nit.ExpenseServices.dto;

import lombok.*;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecurringExpenseDto {
    private Long id;
    private String userId;
    private String merchant;
    private Double amount;
    private String category;
    private String frequency;
    private Date nextDueDate;
}
