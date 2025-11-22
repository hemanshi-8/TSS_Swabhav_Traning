package com.example.hibernate_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hibernate_demo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
