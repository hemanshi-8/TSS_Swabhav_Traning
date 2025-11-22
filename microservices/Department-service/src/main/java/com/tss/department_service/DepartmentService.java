package com.tss.department_service;

import java.util.List;
import com.tss.department_dto.DepartmentRequestDto;
import com.tss.department_dto.DepartmentResponseDto;

public interface DepartmentService {

    List<DepartmentResponseDto> getAllDepartments();

    DepartmentResponseDto getDepartmentById(Long id);

    DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto);
}
