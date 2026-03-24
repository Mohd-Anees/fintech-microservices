package com.fintech.loan_service.repository;

import com.fintech.loan_service.entity.Loan;
import com.fintech.loan_service.enumtype.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository
        extends JpaRepository<Loan, Long> {
    List<Loan> findByCustomerId(Long customerId);
    List<Loan> findByStatus(LoanStatus status);
}

