package com.example.hibernate_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hibernate_demo.dto.CourseRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;
import com.example.hibernate_demo.service.CourseService;

@RestController
@RequestMapping("/studentapp")
public class CourseController {

	@Autowired
	private CourseService courseService;
	
	@PostMapping("/courses")
	public ResponseEntity <CourseResponseDto> addNewCourse(@RequestBody CourseRequestDto dto)
	{
		CourseResponseDto response = courseService.addNewCourse(dto);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/courses/{courseId}/instructors")
	public ResponseEntity<CourseResponseDto> assignInstructor(@PathVariable long courseId,@RequestParam long instructorId)
	{
		CourseResponseDto response = courseService.assignInstructor(courseId, instructorId);
        return ResponseEntity.ok(response);
	}
	
	 @GetMapping("/courses/{id}/instructors")
	    public ResponseEntity<InstructorResponseDto> getInstructorByCourse(
	            @PathVariable("id") long courseId) {
	        return ResponseEntity.ok(courseService.getInstructorByCourseId(courseId));
	    }
	 
	 @PutMapping("/courses/{courseId}/fees")
	 public ResponseEntity<CourseResponseDto> updateCourseFees(
	         @PathVariable long courseId,
	         @RequestParam double newFee) {
	     return ResponseEntity.ok(courseService.updateCourseFees(courseId, newFee));
	 }
}
