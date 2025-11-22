package com.tss.department_service.controller;

import com.tss.department_service.dto.DepartmentRequestDTO;
import com.tss.department_service.dto.DepartmentResponseDTO;
import com.tss.department_service.dto.EmployeeDto;
import com.tss.department_service.dto.EmployeeUpdateRequest;
import com.tss.department_service.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deptservice/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public DepartmentResponseDTO create(@RequestBody DepartmentRequestDTO requestDTO) {
        return service.save(requestDTO);
    }

    @GetMapping("/{id}")
    public DepartmentResponseDTO getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/{id}/employees")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByDepartment(@PathVariable Long id) {
        List<EmployeeDto> employees = service.getEmployeesByDepartment(id);
        return ResponseEntity.ok(employees);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @PathVariable Long id,
            @RequestBody DepartmentRequestDTO requestDTO) {
        DepartmentResponseDTO response = service.updateDepartment(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/employees/{emp_id}/transfer")
    public ResponseEntity<EmployeeDto> transferEmployeeToDepartment(
            @PathVariable("emp_id") long empId,
            @RequestBody EmployeeUpdateRequest updateRequest) {
        EmployeeDto updatedEmployee = service.updateEmployeeDepartment(empId, updateRequest.getNewDeptId());
        return ResponseEntity.ok(updatedEmployee);
    }
}
