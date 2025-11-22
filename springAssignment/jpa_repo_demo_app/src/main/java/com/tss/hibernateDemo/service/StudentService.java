package com.tss.hibernateDemo.service;

import java.util.List;

import com.tss.hibernateDemo.dto.StudentRequestDto;
import com.tss.hibernateDemo.dto.StudentResponseDto;
import com.tss.hibernateDemo.dto.StudentResponsePage;
import com.tss.hibernateDemo.entity.Student;

public interface StudentService {

	List<StudentResponseDto> readAllStudent();    

    StudentResponseDto addNewStudent(StudentRequestDto studentRequestDto);

	List<Student> readStudentByName(String name);

	StudentResponsePage readAllStudents(int pageNo, int pageSize);


}
