package com.tss.department_service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.department_dto.DepartmentRequestDto;
import com.tss.department_dto.DepartmentResponseDto;
import com.tss.department_entity.Department;
import com.tss.department_repository.DepartmentRepository;
import com.tss.department_service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream()
                .map(dep -> new DepartmentResponseDto(dep.getId(), dep.getName(), dep.getDescription()))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with ID: " + id));
        return new DepartmentResponseDto(department.getId(), department.getName(), department.getDescription());
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto) {
        Department department = new Department();
        department.setName(requestDto.getName());
        department.setDescription(requestDto.getDescription());

        Department saved = departmentRepository.save(department);
        return new DepartmentResponseDto(saved.getId(), saved.getName(), saved.getDescription());
    }
}
