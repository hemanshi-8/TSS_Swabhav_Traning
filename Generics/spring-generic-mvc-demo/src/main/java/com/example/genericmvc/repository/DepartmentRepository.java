package com.example.genericmvc.repository;

import com.example.genericmvc.model.Department;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends BaseRepository<Department, Long> {
}
