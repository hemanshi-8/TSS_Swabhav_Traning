package com.example.hibernateDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hibernateDemo.entity.Student;
import com.example.hibernateDemo.service.StudentService;

@RestController
@RequestMapping("/studentapp")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/students")
	public Student addNewStudent (@RequestBody Student student) {
		return studentService.addNewStudent(student);
	}
	
	@GetMapping ("/allStudents")
	public List <Student> readAllStudent(){
		return studentService.readAllStudent();
		}
	
	@GetMapping ("/students/{studentId}")
	public Student readStudentById(@PathVariable int studentId)
	{
		return studentService.readStudentById(studentId);
	}
	
	@GetMapping("/students/roll/{rollNumber}")
	public Student readAStudentByRollnumber(@PathVariable int rollNumber) {
	    return studentService.readAStudentByRollnumber(rollNumber);
	}
	

	@GetMapping("/students/name")
	public Student readAStudentByName(@RequestParam String firstName,
	                                  @RequestParam String lastName) {
	    return studentService.readAStudentByName(firstName, lastName);
	}
}
