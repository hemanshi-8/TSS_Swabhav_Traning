package com.example.genericmvc.dto;

import lombok.Data;

@Data
public class EmployeeCreateRequest {
    private String name;
    private String city;
    private int age;
}
