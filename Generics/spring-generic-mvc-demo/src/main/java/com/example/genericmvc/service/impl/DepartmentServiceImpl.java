package com.example.genericmvc.service.impl;

import com.example.genericmvc.model.Department;
import com.example.genericmvc.model.Employee;
import com.example.genericmvc.repository.DepartmentRepository;
import com.example.genericmvc.repository.EmployeeRepository;
import com.example.genericmvc.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl extends BaseServiceImpl<Department, Long>
        implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;


    public DepartmentServiceImpl(DepartmentRepository departmentRepository,
            EmployeeRepository employeeRepository) {
        super(departmentRepository);
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        return dept.getEmployees();  // returns the list mapped by @OneToMany
    }
    
    @Override
    public Employee addEmployeeToDepartment(Long departmentId, Employee employee) {

        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(dept);   // important: set FK

        dept.getEmployees().add(employee); // maintain relationship

        departmentRepository.save(dept);   // save dept -> auto-save employee

        return employee;
    }
    
    @Override
    public  String assignEmployeeToDepartment(Long deptId, Long empId) {
    	 Department department = departmentRepository.findById(deptId)
                 .orElseThrow(() -> new RuntimeException("Department not found"));

         Employee employee = employeeRepository.findById(empId)
                 .orElseThrow(() -> new RuntimeException("Employee not found"));

         employee.setDepartment(department);
          employeeRepository.save(employee); 
          return "assigned";
    }

}
