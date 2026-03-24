package com.fintech.loan_service.dto;

import com.fintech.loan_service.entity.EmiSchedule;
import com.fintech.loan_service.enumtype.EmiStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmiResponse {

    private Integer emiNumber;

    private LocalDate dueDate;

    private Double emiAmount;

    private Double paidAmount;

    private Double principalComponent;

    private Double interestComponent;

    private Double remainingPrincipal;

    private Double lateFee;

    private EmiStatus status;

}
