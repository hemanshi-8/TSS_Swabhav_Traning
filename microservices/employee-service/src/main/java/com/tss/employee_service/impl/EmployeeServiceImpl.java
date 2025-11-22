package com.tss.employee_service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.tss.employee_dto.DepartmentDto;
import com.tss.employee_dto.EmployeeBasicDto;
import com.tss.employee_dto.EmployeeRequestDto;
import com.tss.employee_dto.EmployeeResponseAPI;
import com.tss.employee_entity.Employee;
import com.tss.employee_repository.EmployeeRepository;
import com.tss.employee_service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ModelMapper modelMapper;

    private static final String DEPARTMENT_SERVICE_URL = "http://localhost:8081/departments/";

    // ✅ Basic list of employees
    @Override
    public List<EmployeeBasicDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(emp -> modelMapper.map(emp, EmployeeBasicDto.class))
                .collect(Collectors.toList());
    }

    // ✅ Single employee basic info
    @Override
    public EmployeeBasicDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
        return modelMapper.map(employee, EmployeeBasicDto.class);
    }

    // ✅ Create employee and return combined Employee + Department info
    @Override
    public EmployeeResponseAPI createEmployee(EmployeeRequestDto requestDto) {
        Employee employee = modelMapper.map(requestDto, Employee.class);
        Employee saved = employeeRepository.save(employee);

        // Fetch department info from Department microservice
        String url = DEPARTMENT_SERVICE_URL + saved.getDepartmentId();
        ResponseEntity<DepartmentDto> response = restTemplate.getForEntity(url, DepartmentDto.class);
        DepartmentDto department = response.getBody();

        // Build final response
        EmployeeBasicDto employeeDto = modelMapper.map(saved, EmployeeBasicDto.class);
        return new EmployeeResponseAPI(employeeDto, department);
    }
}
