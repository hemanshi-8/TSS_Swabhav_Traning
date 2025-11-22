package com.example.hibernate_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class StudentRequestDto {


    private int rollNumber;

    private int age;

    private String firstName;

    private String lastName;

    private String email;

}
