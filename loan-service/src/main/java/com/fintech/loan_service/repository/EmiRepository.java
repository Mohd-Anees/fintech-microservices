package com.fintech.loan_service.repository;

import com.fintech.loan_service.entity.EmiSchedule;
import com.fintech.loan_service.enumtype.EmiStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmiRepository
        extends JpaRepository<EmiSchedule, Long> {

    List<EmiSchedule> findByLoanId(Long loanId);

    Optional<EmiSchedule> findFirstByLoanIdAndStatusInOrderByEmiNumberAsc(
            Long loanId,
            List<EmiStatus> statuses
    );

}

