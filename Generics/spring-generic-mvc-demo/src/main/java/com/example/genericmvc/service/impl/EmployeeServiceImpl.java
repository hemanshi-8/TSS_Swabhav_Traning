package com.example.genericmvc.service.impl;

import org.springframework.stereotype.Service;

import com.example.genericmvc.model.Employee;
import com.example.genericmvc.repository.EmployeeRepository;
import com.example.genericmvc.service.EmployeeService;

@Service
public class EmployeeServiceImpl extends BaseServiceImpl<Employee, Long> implements EmployeeService {

	public EmployeeServiceImpl(EmployeeRepository repository) {
		super(repository);
	}
}
