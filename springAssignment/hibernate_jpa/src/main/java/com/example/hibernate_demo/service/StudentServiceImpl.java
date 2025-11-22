package com.example.hibernate_demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hibernate_demo.dto.StudentResponseDto;
import com.example.hibernate_demo.entity.Student;
import com.example.hibernate_demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepo;

    @Override
    public List<StudentResponseDto> readAllStudents() {
        List<Student> students = studentRepo.findAll();
        List<StudentResponseDto> responses = new ArrayList<>();

        for (Student student : students) {
           
            responses.add(studentToStudentResponseDto(student));
        }

        return responses;
    }
    
    
    private StudentResponseDto studentToStudentResponseDto(Student student) {
    	StudentResponseDto dto = new StudentResponseDto();
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        return dto;
    }
}







