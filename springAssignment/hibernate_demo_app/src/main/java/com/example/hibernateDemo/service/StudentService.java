package com.example.hibernateDemo.service;

import java.util.List;

import com.example.hibernateDemo.entity.Student;

public interface StudentService {

	Student addNewStudent(Student student);
	
	List<Student> readAllStudent();
	
	Student readStudentById(int studentId);
	
	Student readAStudentByRollnumber (int rollNumber);
	
	Student readAStudentByName(String firstName, String lastName);
}
