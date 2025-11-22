package com.tss.employee_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.tss.employee_service.dto.DepartmentDto;
import com.tss.employee_service.dto.EmployeeApiResponse;
import com.tss.employee_service.dto.EmployeeRequestDTO;
import com.tss.employee_service.dto.EmployeeResponseDTO;
import com.tss.employee_service.entity.Employee;
import com.tss.employee_service.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;
    private final DepartmentApiClient deptClient;

//    private final RestTemplate restTemplate;

    private final WebClient webClient;
    
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO requestDTO) {
        // Validate input
        if (requestDTO.getName() == null || requestDTO.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        if (requestDTO.getSalary() <= 0) {
            throw new IllegalArgumentException("Employee salary must be greater than 0");
        }
        if (requestDTO.getDeptId() <= 0) {
            throw new IllegalArgumentException("Department ID must be provided");
        }

        // Verify department exists by calling department service
        try {
            DepartmentDto department = webClient.get()
                    .uri("http://localhost:8084/deptservice/departments/" + requestDTO.getDeptId())
                    .retrieve()
                    .bodyToMono(DepartmentDto.class)
                    .block();

            if (department == null) {
                throw new RuntimeException("Department not found with ID: " + requestDTO.getDeptId());
            }
        } catch (WebClientResponseException.NotFound e) {
            throw new RuntimeException("Department not found with ID: " + requestDTO.getDeptId());
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify department: " + e.getMessage());
        }

        // Create employee
        Employee employee = new Employee();
        employee.setName(requestDTO.getName());
        employee.setSalary(requestDTO.getSalary());
        employee.setDeptId(requestDTO.getDeptId());

        employee = repo.save(employee);

        EmployeeResponseDTO response = new EmployeeResponseDTO();
        response.setEmployeeId(employee.getEmployeeId());
        response.setName(employee.getName());
        response.setSalary(employee.getSalary());
        response.setDeptId(employee.getDeptId());
        return response;
    }

//    public EmployeeApiResponse getEmployeeById(long id) {
//        // Step 1: Find employee
//        Employee employee = repo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
//        
//        // Step 2: Call department service (port 8082)
//        ResponseEntity<DepartmentDto> departmentResponse = restTemplate.getForEntity(
//                "http://localhost:8084/deptservice/departments/" + employee.getDeptId(),
//                DepartmentDto.class
//        );
//
//        // Step 3: Build combined response
//        EmployeeApiResponse response = new EmployeeApiResponse();
//        response.setEmployee(mapToResponseDto(employee));
//        response.setDepartment(departmentResponse.getBody());
//        
//        return response;
//    }
    
    public EmployeeApiResponse getEmployeeById(long id) {
        Employee employee = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));

        // Call department service with error handling
//        DepartmentDto department = null;
//        try {
//            department = webClient.get()
//                    .uri("http://localhost:8084/deptservice/departments/" + employee.getDeptId())
//                    .retrieve()
//                    .bodyToMono(DepartmentDto.class)
//                    .block();
//        } catch (WebClientResponseException.NotFound e) {
//            throw new RuntimeException("Department not found with ID: " + employee.getDeptId());
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to fetch department details: " + e.getMessage());
//        }
        DepartmentDto department = deptClient.getDepartment(employee.getDeptId());

        EmployeeApiResponse response = new EmployeeApiResponse();
        response.setEmployee(mapToResponseDto(employee));
        response.setDepartment(department);

        return response;
    }
    
    private EmployeeResponseDTO mapToResponseDto(Employee employee) {
        return new EmployeeResponseDTO(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getSalary(),
                employee.getDeptId()
        );
    }

    public List<EmployeeResponseDTO> getAllEmployees() {
        return repo.findAll().stream().map(emp -> {
            EmployeeResponseDTO dto = new EmployeeResponseDTO();
            dto.setEmployeeId(emp.getEmployeeId());
            dto.setName(emp.getName());
            dto.setSalary(emp.getSalary());
            dto.setDeptId(emp.getDeptId());
            return dto;
        }).collect(Collectors.toList());
    }

    public EmployeeResponseDTO updateEmployeeDepartment(long employeeId, long newDeptId) {
        // Validate input
        if (newDeptId <= 0) {
            throw new IllegalArgumentException("Department ID must be valid");
        }

        Employee employee = repo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + employeeId));

        // Check if department is same
        if (employee.getDeptId() == newDeptId) {
            throw new IllegalArgumentException("Employee is already in department ID: " + newDeptId);
        }

        // Verify new department exists by calling department service
        try {
            DepartmentDto department = webClient.get()
                    .uri("http://localhost:8084/deptservice/departments/" + newDeptId)
                    .retrieve()
                    .bodyToMono(DepartmentDto.class)
                    .block();

            if (department == null) {
                throw new RuntimeException("Department not found with ID: " + newDeptId);
            }
        } catch (WebClientResponseException.NotFound e) {
            throw new RuntimeException("Department not found with ID: " + newDeptId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify department: " + e.getMessage());
        }

        employee.setDeptId(newDeptId);
        Employee updatedEmployee = repo.save(employee);

        return mapToResponseDto(updatedEmployee);
    }
}
