package com.example.hibernate_demo.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.hibernate_demo.dto.AddressUpdateDto;
import com.example.hibernate_demo.dto.EmployeeRequestDto;
import com.example.hibernate_demo.dto.EmployeeResponseDto;
import com.example.hibernate_demo.dto.EmployeeResponsePage;
import com.example.hibernate_demo.dto.EmployeeWithAddressResponseDto;
import com.example.hibernate_demo.entity.Address;
import com.example.hibernate_demo.entity.Employee;
import com.example.hibernate_demo.exception.EmployeeApiException;
import com.example.hibernate_demo.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    EmployeeRepository employeeRepository;
    
    @Autowired
    private ModelMapper mapper;
    
    @Override
    public EmployeeResponsePage readAllEmployee(int pageSize, int pageNo) {
        
        Pageable pageable = PageRequest.of(pageNo, pageSize);

        Page<Employee> employeePage = employeeRepository.findAll(pageable);

        EmployeeResponsePage responsePage = new EmployeeResponsePage();
        
        responsePage.setTotalElements(employeePage.getTotalElements());
        responsePage.setLastPage(employeePage.isLast());
        responsePage.setSize(employeePage.getSize());
        responsePage.setTotalPages(employeePage.getTotalPages());
        
        List<Employee> employees = new ArrayList<>();
        for (Employee employee : employeePage.getContent()) {
            employees.add(employee);
        }
        responsePage.setContents(employees);

        return responsePage;
    }



    @Override
    public EmployeeResponseDto addNewEmployee(EmployeeRequestDto requestDto) {
        Employee emp = new Employee();
        emp.setName(requestDto.getName());
        emp.setDeptName(requestDto.getDeptName());
        emp.setSalary(requestDto.getSalary());
        emp.setEmail(requestDto.getEmail());
        emp.setAge(requestDto.getAge());
        emp.setAddress(requestDto.getAddress());
        Employee savedEmployee = employeeRepository.save(emp);
              
        return mapper.map(savedEmployee, EmployeeResponseDto.class);
   
    }
    
    
    @Override
    public Employee findEmployeeById(int id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeApiException("Employee not found with id: " + id));
    }


    @Override
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> findEmployeesByDepartment(String deptName) {
        return employeeRepository.findByDeptName(deptName);
    }

    @Override
    public List<Employee> findByName(String name) {
        return employeeRepository.findByName(name);
    }

    @Override
    public EmployeeWithAddressResponseDto getEmployeeWithAddressById(int id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeApiException("Employee not found with id: " + id));

        return new EmployeeWithAddressResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getSalary(),
                employee.getDeptName(),
                employee.getEmail(),
                employee.getAge(),
                employee.getAddress().getCity(),
                employee.getAddress().getState(),
                employee.getAddress().getPincode()
        );
    }
    
    @Override
    public String updateEmployeeAddress(int id, AddressUpdateDto addressUpdateDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeApiException("Employee not found with id: " + id));

        Address address = employee.getAddress();
        if (address == null) {
            address = new Address();
        }

        address.setCity(addressUpdateDto.getCity());
        address.setState(addressUpdateDto.getState());
        address.setPincode(addressUpdateDto.getPincode());

        employee.setAddress(address); 
        employeeRepository.save(employee);

        return "Address updated successfully for Employee ID: " + id;
    }
    
    }
