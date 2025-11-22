package com.example.hibernate_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hibernate_demo.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long>{

}
