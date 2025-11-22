package com.example.hibernate_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeResponseDto {

	
    private String name;

    private double salary;

    private String deptName;
    
}
