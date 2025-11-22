package com.example.hibernate_demo.dto;

import com.example.hibernate_demo.entity.Address;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeRequestDto {

	@NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @Positive(message = "Salary must be positive")
    @DecimalMin(value = "1000.0", message = "Salary must be at least 1000")
    private double salary;

    @NotBlank(message = "Department name cannot be blank")
    @Size(min = 2, max = 30, message = "Department name must be between 2 and 30 characters")
    private String deptName;
    
    
    private String email;
    
    private String age;
   
    
    private Address address;
    
}
