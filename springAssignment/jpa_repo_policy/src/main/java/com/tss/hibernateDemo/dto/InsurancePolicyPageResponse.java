package com.tss.hibernateDemo.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class InsurancePolicyPageResponse {

	private List<InsurancePolicyResponseDto> contents;
    private long totalElements;
    private int size;
    private int pageNo;
    private int totalPages;
    private boolean lastPage;
}
