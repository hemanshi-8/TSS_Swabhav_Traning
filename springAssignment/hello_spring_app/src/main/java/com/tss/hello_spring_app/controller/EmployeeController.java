package com.tss.hello_spring_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hello_spring_app.entity.Department;
import com.tss.hello_spring_app.entity.Employee;

@RestController
@RequestMapping("/app")
public class EmployeeController {

	@Autowired
	private Employee employee;
	@Autowired
	private Department department;
	
	@GetMapping("/employee")
	public Employee getEmployee() {
		return employee;
	}
	
	@GetMapping("/department")
	public Department getDepartment() {
		return department;
	}
	
}
