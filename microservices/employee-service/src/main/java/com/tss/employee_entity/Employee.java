package com.tss.employee_entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "employees")
@Data
public class Employee {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
	    private Long id;

	    @Column(nullable = false, length = 100)
	    private String name;

	    @Column(nullable = false)
	    private Double salary;
	    
	    @Column(name = "department_id", nullable = false)
	    private Long departmentId; 

}
