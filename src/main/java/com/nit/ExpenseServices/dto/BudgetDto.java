package com.nit.ExpenseServices.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BudgetDto {
    private String categoryName;
    private Double amountLimit;
    private String userId;
}
