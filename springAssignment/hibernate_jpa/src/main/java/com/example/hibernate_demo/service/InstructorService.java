package com.example.hibernate_demo.service;

import java.util.List;

import com.example.hibernate_demo.dto.AssignCoursesRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorRequestDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;

public interface InstructorService {
	
	InstructorResponseDto addNewInstructor (InstructorRequestDto dto);
	
	InstructorResponseDto assignCourse (long instructorId,long courseId );
	
	List<InstructorResponseDto> getAllInstructors();
	
	List<CourseResponseDto> getCoursesByInstructorId(long instructorId);
	
	void removeCourseFromInstructor(long instructorId, long courseId);
	
	InstructorResponseDto assignMultipleCourses(long instructorId, AssignCoursesRequestDto dto);


}
