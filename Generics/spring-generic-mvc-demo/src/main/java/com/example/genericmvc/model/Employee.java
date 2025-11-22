package com.example.genericmvc.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String city;
    private int age;
    
    @ManyToOne
    @JoinColumn(name = "department_id")   // FK column in employee table
    private Department department;
}
