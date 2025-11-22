package com.example.hibernate_demo.service;

import java.util.List;

import com.example.hibernate_demo.dto.AddressUpdateDto;
import com.example.hibernate_demo.dto.EmployeeRequestDto;
import com.example.hibernate_demo.dto.EmployeeResponseDto;
import com.example.hibernate_demo.dto.EmployeeResponsePage;
import com.example.hibernate_demo.dto.EmployeeWithAddressResponseDto;
import com.example.hibernate_demo.entity.Employee;

public interface EmployeeService {
    
    EmployeeResponsePage readAllEmployee(int pageno, int pagesize);
    
    EmployeeResponseDto addNewEmployee(EmployeeRequestDto employee);
    
    Employee findEmployeeById(int id);
    
    void deleteEmployee(int id);
    
    List<Employee> findEmployeesByDepartment(String deptName);
    
    List<Employee> findByName(String name);
    
    EmployeeWithAddressResponseDto getEmployeeWithAddressById(int id);
    
    String updateEmployeeAddress(int id, AddressUpdateDto addressUpdateDto);

}