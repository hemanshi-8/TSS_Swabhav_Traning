package com.example.hibernate_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class CourseResponseDto {
	
	private long courseId;

	private String courseName;
	
	private int duration;

	private double fees;
	
	
}
