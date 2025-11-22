package com.tss.hibernateDemo.service;

import com.tss.hibernateDemo.dto.InsurancePolicyPageResponse;
import com.tss.hibernateDemo.dto.InsurancePolicyRequestDto;
import com.tss.hibernateDemo.dto.InsurancePolicyResponseDto;

public interface InsurancePolicyService {
	
	 InsurancePolicyResponseDto createPolicy(InsurancePolicyRequestDto dto);

	    InsurancePolicyPageResponse getAllPolicies(int pageNo, int pageSize);

	    InsurancePolicyResponseDto getPolicyById(Long id);

	    InsurancePolicyPageResponse searchByHolderName(String name, int pageNo, int pageSize);

	    InsurancePolicyPageResponse findWithDurationLessThanYears(int years, int pageNo, int pageSize);

	    void deleteByPolicyNumber(String policyNumber);

}
