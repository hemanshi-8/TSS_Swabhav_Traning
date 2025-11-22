package com.example.genericmvc.controller;

import com.example.genericmvc.dto.EmployeeCreateRequest;
import com.example.genericmvc.model.Department;
import com.example.genericmvc.model.Employee;
import com.example.genericmvc.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController extends BaseController<Department, Long> {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService service) {
        super(service);
        this.departmentService = service;
    }

    // Custom endpoint: Get all employees for a department
    @GetMapping("/{id}/employees")
    public List<Employee> getEmployees(@PathVariable Long id) {
        return departmentService.getEmployeesByDepartment(id);
    }
    
    @PostMapping("/{id}/employees")
    public Employee addEmployeeToDepartment(
            @PathVariable Long id,
            @RequestBody EmployeeCreateRequest request) {

        Employee employee = Employee.builder()
                .name(request.getName())
                .city(request.getCity())
                .age(request.getAge())
                .build();

        return departmentService.addEmployeeToDepartment(id, employee);
    }
    
    @PutMapping("/{deptId}/employees/{empId}")
    public String assignEmployee(
            @PathVariable Long deptId,
            @PathVariable Long empId) {

        return departmentService.assignEmployeeToDepartment(deptId, empId);
    }


}
