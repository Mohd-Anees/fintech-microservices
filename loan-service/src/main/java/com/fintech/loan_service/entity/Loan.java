package com.fintech.loan_service.entity;

import com.fintech.loan_service.enumtype.LoanStatus;
import com.fintech.loan_service.enumtype.LoanType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "loans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    private String accountNumber;

    @Enumerated(EnumType.STRING)
    private LoanType loanType;

    private Double principalAmount;

    private Double interestRate;

    private Integer tenureMonths;

    private Double remainingPrincipal;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime approvedAt;

    private LocalDateTime closedAt;
}
