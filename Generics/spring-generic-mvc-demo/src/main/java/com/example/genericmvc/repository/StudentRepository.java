package com.example.genericmvc.repository;

import com.example.genericmvc.model.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends BaseRepository<Student, Long> {
}
