package com.example.hibernate_demo.service;

import com.example.hibernate_demo.dto.CourseRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;

public interface CourseService {

	CourseResponseDto addNewCourse(CourseRequestDto dto);
	
	CourseResponseDto assignInstructor (long courseId,long instructorId );

	InstructorResponseDto getInstructorByCourseId(long courseId);
	
	CourseResponseDto updateCourseFees(long courseId, double newFee);
}
