package com.fintech.loan_service.entity;

import com.fintech.loan_service.enumtype.LoanType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "loan_policy")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private LoanType loanType;

    private Double interestRate;

    private Double processingFeePercent;

    private Double prepaymentPenaltyPercent;

    private Integer graceDays;

    private Double lateFeePercent;

    private LocalDateTime createdAt;
}
