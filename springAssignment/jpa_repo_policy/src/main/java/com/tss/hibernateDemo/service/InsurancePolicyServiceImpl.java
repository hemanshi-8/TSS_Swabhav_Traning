package com.tss.hibernateDemo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tss.hibernateDemo.dto.InsurancePolicyPageResponse;
import com.tss.hibernateDemo.dto.InsurancePolicyRequestDto;
import com.tss.hibernateDemo.dto.InsurancePolicyResponseDto;
import com.tss.hibernateDemo.entity.InsurancePolicy;
import com.tss.hibernateDemo.repository.InsurancePolicyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsurancePolicyServiceImpl implements InsurancePolicyService {

	private final InsurancePolicyRepository repository;
	
	private String generatePolicyNumber() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
	
	private InsurancePolicyResponseDto mapToResponse(InsurancePolicy policy) {
        InsurancePolicyResponseDto dto = new InsurancePolicyResponseDto();
        dto.setId(policy.getId());
        dto.setPolicyNumber(policy.getPolicyNumber());
        dto.setHolderName(policy.getHolderName());
        dto.setStartDate(policy.getStartDate());
        dto.setEndDate(policy.getEndDate());
        dto.setAmount(policy.getAmount());
        dto.setDurationYears(policy.getDurationYears());
        return dto;
    }

	  
	
	@Override
	public InsurancePolicyResponseDto createPolicy(InsurancePolicyRequestDto dto) {
		String policyNumber = generatePolicyNumber();
        while (repository.existsByPolicyNumber(policyNumber)) {
            policyNumber = generatePolicyNumber();
        }
        
        InsurancePolicy policy = new InsurancePolicy();
        policy.setPolicyNumber(policyNumber);
        policy.setHolderName(dto.getHolderName());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setAmount(dto.getAmount());
		
        InsurancePolicy saved = repository.save(policy);
        return mapToResponse(saved);
	}

	@Override
	public InsurancePolicyPageResponse getAllPolicies(int pageNo, int pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<InsurancePolicy> page = repository.findAll(pageable);

        List<InsurancePolicyResponseDto> responses = new ArrayList<>();
        for (InsurancePolicy p : page.getContent()) {
            responses.add(mapToResponse(p));
        }

        return new InsurancePolicyPageResponse(
                responses,
                page.getTotalElements(),
                page.getSize(),
                page.getNumber(),
                page.getTotalPages(),
                page.isLast()
        );
	}

	@Override
	public InsurancePolicyResponseDto getPolicyById(Long id) {
		InsurancePolicy policy = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
        return mapToResponse(policy);
	}

	@Override
	public InsurancePolicyPageResponse searchByHolderName(String name, int pageNo, int pageSize) {
		 Pageable pageable = PageRequest.of(pageNo, pageSize);
	        Page<InsurancePolicy> page = repository.findByHolderNameContainingIgnoreCase(name, pageable);

	        List<InsurancePolicyResponseDto> responses = new ArrayList<>();
	        for (InsurancePolicy p : page.getContent()) {
	            responses.add(mapToResponse(p));
	        }

	        return new InsurancePolicyPageResponse(
	                responses,
	                page.getTotalElements(),
	                page.getSize(),
	                page.getNumber(),
	                page.getTotalPages(),
	                page.isLast()
	        );
	}

	@Override
	public InsurancePolicyPageResponse findWithDurationLessThanYears(int years, int pageNo, int pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<InsurancePolicy> page = repository.findAll(pageable);

        List<InsurancePolicyResponseDto> responses = new ArrayList<>();
        for (InsurancePolicy p : page.getContent()) {
            if (p.getDurationYears() < years) {
                responses.add(mapToResponse(p));
            }
        }

        return new InsurancePolicyPageResponse(
                responses,
                responses.size(),
                page.getSize(),
                page.getNumber(),
                page.getTotalPages(),
                page.isLast()
        );
	}

	@Override
	public void deleteByPolicyNumber(String policyNumber) {
		repository.deleteByPolicyNumber(policyNumber);
		
	}

}
