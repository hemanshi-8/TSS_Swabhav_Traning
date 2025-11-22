package com.example.genericmvc.controller;

import com.example.genericmvc.model.Student;
import com.example.genericmvc.service.StudentService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController extends BaseController<Student, Long> {

    public StudentController(StudentService service) {
        super(service);
    }
}
