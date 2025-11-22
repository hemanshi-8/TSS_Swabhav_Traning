package com.tss.employee_controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.employee_dto.EmployeeBasicDto;
import com.tss.employee_dto.EmployeeRequestDto;
import com.tss.employee_dto.EmployeeResponseAPI;
import com.tss.employee_service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // ✅ Get all employees (basic info only)
    @GetMapping
    public ResponseEntity<List<EmployeeBasicDto>> getAllEmployees() {
        List<EmployeeBasicDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    // ✅ Get single employee by ID (basic info only)
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeBasicDto> getEmployeeById(@PathVariable Long id) {
        EmployeeBasicDto employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    // ✅ Create new employee (with Department info from another microservice)
    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseAPI> createEmployee(@Valid @RequestBody EmployeeRequestDto requestDto) {
        EmployeeResponseAPI savedEmployee = employeeService.createEmployee(requestDto);
        return ResponseEntity.ok(savedEmployee);
    }
}
