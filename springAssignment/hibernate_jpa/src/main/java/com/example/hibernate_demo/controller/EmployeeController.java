package com.example.hibernate_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hibernate_demo.dto.AddressUpdateDto;
import com.example.hibernate_demo.dto.EmployeeRequestDto;
import com.example.hibernate_demo.dto.EmployeeResponseDto;
import com.example.hibernate_demo.dto.EmployeeResponsePage;
import com.example.hibernate_demo.dto.EmployeeWithAddressResponseDto;
import com.example.hibernate_demo.entity.Employee;
import com.example.hibernate_demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employeeapp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


    @GetMapping("/readAll")
    public ResponseEntity<EmployeeResponsePage> readAllEmployee(
            @RequestParam int pageno,
            @RequestParam int pagesize) {
        return ResponseEntity.ok(employeeService.readAllEmployee(pageno, pagesize));
    }

    @PostMapping("/addNew")
    public ResponseEntity<EmployeeResponseDto> addNewEmployee(
            @Valid @RequestBody EmployeeRequestDto employee) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.addNewEmployee(employee));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Employee> findEmployeeById(@PathVariable int id) {
        Employee dbEmployee = employeeService.findEmployeeById(id);

        if (dbEmployee == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(dbEmployee);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee with ID " + id + " deleted successfully.");
    }

    @GetMapping("/department/{deptName}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String deptName) {
        return ResponseEntity.ok(employeeService.findEmployeesByDepartment(deptName));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Employee>> getByName(@PathVariable String name) {
        return ResponseEntity.ok(employeeService.findByName(name));
    }
    
    @GetMapping("/with-address/{id}")
    public ResponseEntity<EmployeeWithAddressResponseDto> getEmployeeWithAddress(@PathVariable int id) {
        EmployeeWithAddressResponseDto response = employeeService.getEmployeeWithAddressById(id);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}/address")
    public ResponseEntity<String> updateEmployeeAddress(
            @PathVariable int id,
            @RequestBody AddressUpdateDto addressUpdateDto) {

        String response = employeeService.updateEmployeeAddress(id, addressUpdateDto);
        return ResponseEntity.ok(response);
    }
}
