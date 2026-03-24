package com.fintech.loan_service.entity;

import com.fintech.loan_service.enumtype.EmiStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "emi_schedule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmiSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long loanId;

    private Integer emiNumber;

    private LocalDate dueDate;

    private Double emiAmount;

    private Double paidAmount;

    private Double lateFee;

    private Double principalComponent;

    private Double interestComponent;

    private Double remainingPrincipal;

    @Enumerated(EnumType.STRING)
    private EmiStatus status;
}
