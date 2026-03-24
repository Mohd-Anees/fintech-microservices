package com.fintech.loan_service.dto;

import com.fintech.loan_service.enumtype.LoanStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplyLoanResponse {

    private Long loanId;
    private LoanStatus status;
}
