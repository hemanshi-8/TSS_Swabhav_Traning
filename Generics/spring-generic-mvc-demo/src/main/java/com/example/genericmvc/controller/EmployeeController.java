package com.example.genericmvc.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.genericmvc.model.Employee;
import com.example.genericmvc.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController extends BaseController<Employee, Long> {

    public EmployeeController(EmployeeService service) {
        super(service);
    }
}
