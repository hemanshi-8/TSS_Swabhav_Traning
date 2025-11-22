package com.example.hibernate_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hibernate_demo.dto.StudentResponseDto;
import com.example.hibernate_demo.service.StudentService;


@RestController
@RequestMapping("/Student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/GetAll")
	public List<StudentResponseDto> readAllStudent(){
		return studentService.readAllStudents();
	}

}
