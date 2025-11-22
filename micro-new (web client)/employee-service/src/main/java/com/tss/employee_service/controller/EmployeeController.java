package com.tss.employee_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.employee_service.dto.EmployeeApiResponse;
import com.tss.employee_service.dto.EmployeeDeptUpdateDTO;
import com.tss.employee_service.dto.EmployeeRequestDTO;
import com.tss.employee_service.dto.EmployeeResponseDTO;
import com.tss.employee_service.service.EmployeeService;

@RestController
@RequestMapping("/empservice/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public EmployeeResponseDTO createEmployee(@RequestBody EmployeeRequestDTO requestDTO) {
        return service.addEmployee(requestDTO);
    }

    @GetMapping("/{emp_id}")
    public ResponseEntity<EmployeeApiResponse> getEmployeeById(@PathVariable("emp_id") long empId) {
        return ResponseEntity.ok(service.getEmployeeById(empId));
        }

    @GetMapping
    public List<EmployeeResponseDTO> getAllEmployees() {
        return service.getAllEmployees();
    }

    @PatchMapping("/{emp_id}/department")
    public ResponseEntity<EmployeeResponseDTO> updateEmployeeDepartment(
            @PathVariable("emp_id") long empId,
            @RequestBody EmployeeDeptUpdateDTO updateDTO) {
        EmployeeResponseDTO response = service.updateEmployeeDepartment(empId, updateDTO.getDeptId());
        return ResponseEntity.ok(response);
    }
}
