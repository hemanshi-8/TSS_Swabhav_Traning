package com.tss.department_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentEmployeesResponseDTO {

    private Long deptId;
    private String deptName;
    private List<EmployeeDto> employees;  // nested DTO for employees
}
