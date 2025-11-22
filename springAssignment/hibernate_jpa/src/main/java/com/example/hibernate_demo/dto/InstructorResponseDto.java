package com.example.hibernate_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InstructorResponseDto {

	private long instructorId;
	private String name;
	private String qualification;
	private int experience;
}
