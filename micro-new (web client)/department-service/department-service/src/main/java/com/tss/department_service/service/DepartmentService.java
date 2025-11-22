package com.tss.department_service.service;

import com.tss.department_service.dto.DepartmentRequestDTO;
import com.tss.department_service.dto.DepartmentResponseDTO;
import com.tss.department_service.dto.EmployeeDto;
import com.tss.department_service.dto.EmployeeUpdateRequest;
import com.tss.department_service.entity.Department;
import com.tss.department_service.exception.DepartmentNotFoundException;
import com.tss.department_service.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;
    private final WebClient webClient;

    public DepartmentService(DepartmentRepository repo, WebClient webClient) {
        this.repo = repo;
        this.webClient = webClient;
    }

    public DepartmentResponseDTO save(DepartmentRequestDTO requestDTO) {

        Department department = new Department();
        department.setDeptName(requestDTO.getDeptName());

        department = repo.save(department);

        DepartmentResponseDTO response = new DepartmentResponseDTO();
        response.setDeptId(department.getDeptId());
        response.setDeptName(department.getDeptName());
        return response;
    }

    public DepartmentResponseDTO getById(Long id) {
        Department dept = repo.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with ID: " + id));

        DepartmentResponseDTO response = new DepartmentResponseDTO();
        response.setDeptId(dept.getDeptId());
        response.setDeptName(dept.getDeptName());
        return response;
    }

    public List<EmployeeDto> getEmployeesByDepartment(Long deptId) {
        // First verify department exists
        Department dept = repo.findById(deptId)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with ID: " + deptId));

        // Call employee service to get all employees
        try {
            List<EmployeeDto> allEmployees = webClient.get()
                    .uri("http://localhost:8083/empservice/employees")
                    .retrieve()
                    .bodyToFlux(EmployeeDto.class)
                    .collectList()
                    .block();

            // Filter employees by department ID
            if (allEmployees != null) {
                return allEmployees.stream()
                        .filter(emp -> emp.getDeptId() == deptId)
                        .toList();
            }
            return List.of();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch employees from employee service: " + e.getMessage());
        }
    }

    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO requestDTO) {
        // Validate input
        if (requestDTO.getDeptName() == null || requestDTO.getDeptName().trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }

        // Find existing department
        Department existingDept = repo.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with ID: " + id));

        // Check if the new name is same as existing
        if (existingDept.getDeptName().equals(requestDTO.getDeptName().trim())) {
            throw new IllegalArgumentException("New department name is same as the existing name. No update needed.");
        }

        // Update department
        existingDept.setDeptName(requestDTO.getDeptName().trim());
        Department updatedDept = repo.save(existingDept);

        // Prepare response
        DepartmentResponseDTO response = new DepartmentResponseDTO();
        response.setDeptId(updatedDept.getDeptId());
        response.setDeptName(updatedDept.getDeptName());
        return response;
    }

    public EmployeeDto updateEmployeeDepartment(long employeeId, long newDeptId) {
        // Verify new department exists
        Department newDept = repo.findById(newDeptId)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with ID: " + newDeptId));

        // Call employee service to update employee's department
        try {
            Map<String, Long> requestBody = new HashMap<>();
            requestBody.put("deptId", newDeptId);

            EmployeeDto updatedEmployee = webClient.patch()
                    .uri("http://localhost:8083/empservice/employees/" + employeeId + "/department")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(EmployeeDto.class)
                    .block();

            return updatedEmployee;
        } catch (Exception e) {
            throw new RuntimeException("Failed to update employee department: " + e.getMessage());
        }
    }
}
