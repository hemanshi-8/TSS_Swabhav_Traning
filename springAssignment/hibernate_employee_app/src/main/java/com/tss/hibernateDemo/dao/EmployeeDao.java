package com.tss.hibernateDemo.dao;

import java.util.List;

import com.tss.hibernateDemo.entity.Employee;

public interface EmployeeDao {

	Employee addNewEmployee(Employee employee);
	
    List<Employee> readAllEmployee();
    Employee readEmployeeById(Long id);
    List<Employee> readEmployeeByName(String name);
    List<Employee> readEmployeeByDeptname(String deptName);
	
}
