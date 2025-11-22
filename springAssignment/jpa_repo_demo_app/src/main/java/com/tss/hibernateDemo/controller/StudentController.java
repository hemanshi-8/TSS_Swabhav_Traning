package com.tss.hibernateDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hibernateDemo.dto.StudentRequestDto;
import com.tss.hibernateDemo.dto.StudentResponseDto;
import com.tss.hibernateDemo.entity.Student;
import com.tss.hibernateDemo.service.StudentServiceImpl;

@RestController
@RequestMapping("/studentapp")
public class StudentController {

	
	@Autowired
	private StudentServiceImpl studentServiceImpl;
	
	@GetMapping("/allStudents")
	public List<StudentResponseDto> readAllStudents(){
		return studentServiceImpl.readAllStudent();
	}
	
	@PostMapping("/addNewStudent")
	public StudentResponseDto addNewStudent(@RequestBody StudentRequestDto studentRequestDto) {
		return studentServiceImpl.addNewStudent(studentRequestDto);
	}
	
	@GetMapping ("/getStudentByName")
	public List<Student> readStudentByName(String name){
		return studentServiceImpl.readStudentByName(name);
		
	}
}
