package com.example.hibernate_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hibernate_demo.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{

}
