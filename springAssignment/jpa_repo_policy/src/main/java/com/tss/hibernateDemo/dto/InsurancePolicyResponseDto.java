package com.tss.hibernateDemo.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class InsurancePolicyResponseDto {

	private Long id;
    private String policyNumber;
    private String holderName;
    private LocalDate startDate;
    private LocalDate endDate;
    private double amount;
    private int durationYears;
}
