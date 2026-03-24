package com.fintech.loan_service.repository;

import com.fintech.loan_service.entity.Loan;
import com.fintech.loan_service.entity.LoanPolicy;
import com.fintech.loan_service.enumtype.LoanType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanPolicyRepository
        extends JpaRepository<LoanPolicy, Long> {

    Optional<LoanPolicy> findByLoanType(LoanType loanType);

}
