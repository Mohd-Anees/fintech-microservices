package com.fintech.loan_service.dto;

import com.fintech.loan_service.enumtype.LoanStatus;
import com.fintech.loan_service.enumtype.LoanType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanResponse {

    private Long loanId;
    private Long customerId;
    private String accountNumber;
    private LoanType loanType;

    private Double principalAmount;
    private Double interestRate;
    private Integer tenureMonths;
    private Double remainingPrincipal;

    private LoanStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
    private LocalDateTime closedAt;

    private List<EmiResponse> emis;
}
