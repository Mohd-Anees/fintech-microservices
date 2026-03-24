package com.fintech.loan_service.util;

import org.springframework.stereotype.Component;

@Component
public class EmiCalculator {

    public double calculateEmi(double principal,
                               double annualRate,
                               int tenureMonths) {

        double monthlyRate = annualRate / 12 / 100;

        double emi = (principal * monthlyRate *
                Math.pow(1 + monthlyRate, tenureMonths)) /
                (Math.pow(1 + monthlyRate, tenureMonths) - 1);

        return Math.round(emi * 100.0) / 100.0;
    }
}
