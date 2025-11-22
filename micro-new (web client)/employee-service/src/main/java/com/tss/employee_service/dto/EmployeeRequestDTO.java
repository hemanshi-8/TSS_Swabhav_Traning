package com.tss.employee_service.dto;

import lombok.Data;

@Data
public class EmployeeRequestDTO {
    private String name;
    private double salary;
    private long deptId;
}
