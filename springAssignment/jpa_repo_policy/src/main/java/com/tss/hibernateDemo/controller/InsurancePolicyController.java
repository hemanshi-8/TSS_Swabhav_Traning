package com.tss.hibernateDemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hibernateDemo.dto.InsurancePolicyPageResponse;
import com.tss.hibernateDemo.dto.InsurancePolicyRequestDto;
import com.tss.hibernateDemo.dto.InsurancePolicyResponseDto;
import com.tss.hibernateDemo.service.InsurancePolicyService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/policies")
@RequiredArgsConstructor
public class InsurancePolicyController {

	private final InsurancePolicyService service;
	
	@PostMapping("/create")
	public ResponseEntity<InsurancePolicyResponseDto> createPolicy(
            @RequestBody InsurancePolicyRequestDto requestDto) {
        return ResponseEntity.ok(service.createPolicy(requestDto));
    }
	
	@GetMapping("/getAllPolicies")
    public ResponseEntity<InsurancePolicyPageResponse> getAllPolicies(
            @RequestParam() int pageNo,
            @RequestParam() int pageSize) {
        return ResponseEntity.ok(service.getAllPolicies(pageNo, pageSize));
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<InsurancePolicyResponseDto> getPolicyById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPolicyById(id));
    }
	
	 @GetMapping("/searchByName")
	    public ResponseEntity<InsurancePolicyPageResponse> searchByHolderName(
	            @RequestParam String name,
	            @RequestParam() int pageNo,
	            @RequestParam() int pageSize) {
	        return ResponseEntity.ok(service.searchByHolderName(name, pageNo, pageSize));
	    }
	 
	 @GetMapping("/duration")
	    public ResponseEntity<InsurancePolicyPageResponse> findWithDurationLessThanYears(
	            @RequestParam int years,
	            @RequestParam() int pageNo,
	            @RequestParam() int pageSize) {
	        return ResponseEntity.ok(service.findWithDurationLessThanYears(years, pageNo, pageSize));
	    }
	 
	 @Transactional
	 @DeleteMapping("/{policyNumber}")
	    public ResponseEntity<String> deleteByPolicyNumber(@PathVariable String policyNumber) {
	        service.deleteByPolicyNumber(policyNumber);
	        return ResponseEntity.ok("Policy deleted successfully with policy number: " + policyNumber);
	    }
}
