package com.nit.ExpenseServices.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDto {
    private String name;
    private String userId;
}
