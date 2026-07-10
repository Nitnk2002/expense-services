package com.nit.ExpenseServices.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "recurring_expenses")
@JsonIgnoreProperties(ignoreUnknown = true)
public class RecurringExpense {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "merchant", nullable = false)
    private String merchant;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "frequency", nullable = false)
    private String frequency; // e.g. "MONTHLY"

    @Column(name = "next_due_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date nextDueDate;
}
