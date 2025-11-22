package com.example.hibernate_demo.service;

import java.util.List;

import com.example.hibernate_demo.dto.StudentResponseDto;

public interface StudentService {
	public List<StudentResponseDto> readAllStudents();

}
