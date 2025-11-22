package com.tss.hibernateDemo.dto;

import java.util.List;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data

public class StudentResponsePage {

	  private List<StudentResponseDto> contents; // Use DTOs, not entities
	    private long totalElements;                // Changed to long
	    private int size;
	    private int pageNo;                        // ✅ Added this
	    private int totalPages;
	    private boolean isLastPage;
}
