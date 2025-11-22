package com.tss.hibernateDemo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.tss.hibernateDemo.entity.InsurancePolicy;

public interface InsurancePolicyRepository extends JpaRepository<InsurancePolicy, Long> {

	boolean existsByPolicyNumber(String policyNumber);

    InsurancePolicy findByPolicyNumber(String policyNumber);

    void deleteByPolicyNumber(String policyNumber);

    Page<InsurancePolicy> findByHolderNameContainingIgnoreCase(String holderName, Pageable pageable);
}
