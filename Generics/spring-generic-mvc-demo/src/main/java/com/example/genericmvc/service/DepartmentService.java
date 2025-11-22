package com.example.genericmvc.service;

import com.example.genericmvc.model.Department;
import com.example.genericmvc.model.Employee;

import java.util.List;

public interface DepartmentService extends BaseService<Department, Long> {
    List<Employee> getEmployeesByDepartment(Long departmentId);
    Employee addEmployeeToDepartment(Long departmentId, Employee employee);
    String assignEmployeeToDepartment(Long deptId, Long empId);

}
