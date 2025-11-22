package com.tss.hibernateDemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.hibernateDemo.dao.EmployeeDao;
import com.tss.hibernateDemo.entity.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	
	 @Autowired
	    private EmployeeDao employeeDao;

	    @Override
	    public Employee addNewEmployee(Employee employee) {
	       return employeeDao.addNewEmployee(employee);
	    }

	    @Override
	    public List<Employee> readAllEmployee() {
	        return employeeDao.readAllEmployee();
	    }

	    @Override
	    public Employee readEmployeeById(Long id) {
	        return employeeDao.readEmployeeById(id);
	    }

	    @Override
	    public List<Employee> readEmployeeByName(String name) {
	        return employeeDao.readEmployeeByName(name);
	    }

	    @Override
	    public List<Employee> readEmployeeByDeptname(String deptName) {
	        return employeeDao.readEmployeeByDeptname(deptName);
	    }
	
}
