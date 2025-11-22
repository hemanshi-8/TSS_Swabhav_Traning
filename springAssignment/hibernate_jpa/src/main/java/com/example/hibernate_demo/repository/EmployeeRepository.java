package com.example.hibernate_demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hibernate_demo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
    List<Employee> findByDeptName(String deptName);
    
    List<Employee> findByName(String Name);
}
