package com.example.genericmvc.service.impl;

import com.example.genericmvc.model.Student;
import com.example.genericmvc.repository.StudentRepository;
import com.example.genericmvc.service.StudentService;

import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl extends BaseServiceImpl<Student, Long> implements StudentService{

    public StudentServiceImpl(StudentRepository repository) {
        super(repository);
    }
}
