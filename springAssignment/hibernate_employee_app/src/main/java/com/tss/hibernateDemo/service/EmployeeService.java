package com.tss.hibernateDemo.service;

import java.util.List;

import com.tss.hibernateDemo.entity.Employee;

public interface EmployeeService {

	 Employee addNewEmployee(Employee employee);
	    List<Employee> readAllEmployee();
	    Employee readEmployeeById(Long id);
	    List<Employee> readEmployeeByName(String name);
	    List<Employee> readEmployeeByDeptname(String deptName);
	
}
