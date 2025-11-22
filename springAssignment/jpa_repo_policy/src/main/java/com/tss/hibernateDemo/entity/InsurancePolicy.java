package com.tss.hibernateDemo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@RequiredArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "insurance_policy")
public class InsurancePolicy {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY) //Auto Incremented
	@Column (name ="id")
	private long Id;
	@Column(name = "policy_number", nullable = false, unique = true, length = 32)
    private String policyNumber;
	@Column(name = "holder_name", nullable = false, length = 100)
    private String holderName;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private double amount;
	
    public int getDurationYears() {
        return java.time.Period.between(startDate, endDate).getYears();
    }

	
	
}
