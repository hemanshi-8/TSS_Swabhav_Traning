package com.tss.hibernateDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hibernateDemo.entity.Employee;
import com.tss.hibernateDemo.service.EmployeeService;

@RestController
@RequestMapping("/employeeapp")
public class EmployeeController {

	 @Autowired
	    private EmployeeService employeeService;

	    @PostMapping("/employee")
	    public Employee addNewEmployee(@RequestBody Employee employee) {
	        return employeeService.addNewEmployee(employee);
	    }

	    @GetMapping("/allemployee")
	    public List<Employee> readAllEmployee() {
	        return employeeService.readAllEmployee();
	    }

	    @GetMapping("/employee/id/{id}")
	    public Employee readEmployeeById(@PathVariable Long id) {
	        return employeeService.readEmployeeById(id);
	    }

	    @GetMapping("/employee/name/{name}")
	    public List<Employee> readEmployeeByName(@PathVariable String name) {
	        return employeeService.readEmployeeByName(name);
	    }

	    // Get employees by department name
	    @GetMapping("employee/dept/{deptName}")
	    public List<Employee> readEmployeeByDeptname(@PathVariable String deptName) {
	        return employeeService.readEmployeeByDeptname(deptName);
	    }
}
