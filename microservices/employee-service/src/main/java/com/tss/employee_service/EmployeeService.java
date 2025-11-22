package com.tss.employee_service;

import java.util.List;

import com.tss.employee_dto.EmployeeRequestDto;
import com.tss.employee_dto.EmployeeBasicDto;
import com.tss.employee_dto.EmployeeResponseAPI;

public interface EmployeeService {

    // Get all employees - basic info only
    List<EmployeeBasicDto> getAllEmployees();

    // Get single employee - basic info only
    EmployeeBasicDto getEmployeeById(Long id);

    // Create employee - returns nested response with department info
    EmployeeResponseAPI createEmployee(EmployeeRequestDto requestDto);
}
