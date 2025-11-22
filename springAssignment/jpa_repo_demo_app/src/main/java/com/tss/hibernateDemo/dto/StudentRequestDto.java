package com.tss.hibernateDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class StudentRequestDto {

	private String firstName;
	private String lastName;
	private int rollNumber;
	private String email;
	
	
	
}
