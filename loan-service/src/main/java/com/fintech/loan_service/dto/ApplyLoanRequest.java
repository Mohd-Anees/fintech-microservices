package com.fintech.loan_service.dto;

import com.fintech.loan_service.enumtype.LoanType;
import lombok.Data;

@Data
public class ApplyLoanRequest {

    private Long customerId;

    private String accountNumber;

    private LoanType loanType;

    private Double amount;

    private Integer tenureMonths;
}
