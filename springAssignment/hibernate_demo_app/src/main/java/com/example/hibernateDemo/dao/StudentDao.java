package com.example.hibernateDemo.dao;

import java.util.List;

import com.example.hibernateDemo.entity.Student;

public interface StudentDao {

	Student addNewStudent (Student student);
	
	List <Student> readAllStudent();
	
	Student readStudentById(int studentId);
	
	Student readAStudentByRollnumber(int rollNumber);
	
	Student readAStudentByName(String firstName, String lastName);
}
