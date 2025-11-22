package com.tss.employee_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseAPI {
	
	private EmployeeBasicDto employee;
    private DepartmentDto department;

}
