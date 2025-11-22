package com.example.hibernate_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeWithAddressResponseDto {
    

    private int id;
    private String name;
    private double salary;
    private String deptName;
    private String email;
    private String age;

    // Address fields
    private String city;
    private String state;
    private int pincode;

}
