package com.example.hibernate_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hibernate_demo.dto.AssignCoursesRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorRequestDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;
import com.example.hibernate_demo.exception.StudentApiException;
import com.example.hibernate_demo.service.InstructorService;

@RestController
@RequestMapping("/studentapp")
public class InstructorController {
	
	@Autowired
	private InstructorService instructorService;
	
	@PostMapping("/instructors")
	public ResponseEntity<InstructorResponseDto> addNewInstructor(@RequestBody InstructorRequestDto dto )
	{
		InstructorResponseDto response = instructorService.addNewInstructor(dto);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/instructors/{instructorId}/courses")
	public ResponseEntity<InstructorResponseDto> assignCourses(@PathVariable long instructorId , @RequestParam long courseId)
	{
		return ResponseEntity.ok(instructorService.assignCourse(instructorId, courseId));
	}
	
	@GetMapping("/instructors")
    public ResponseEntity<List<InstructorResponseDto>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }
	

    @GetMapping("/instructors/{id}/courses")
    public ResponseEntity<List<CourseResponseDto>> getCoursesByInstructor(
            @PathVariable("id") long instructorId) {
        return ResponseEntity.ok(instructorService.getCoursesByInstructorId(instructorId));
    }
    

    @DeleteMapping("/instructors/{instructorId}/courses/{courseId}")
    public ResponseEntity<String> removeCourseFromInstructor(
            @PathVariable long instructorId,
            @PathVariable long courseId) {

        instructorService.removeCourseFromInstructor(instructorId, courseId);
        return ResponseEntity.ok("Course removed from instructor successfully");
    }
    
    @PutMapping("/instructors/{instructorId}/assignCourses")
    public ResponseEntity<?> assignMultipleCourses(
            @PathVariable long instructorId,
            @RequestBody AssignCoursesRequestDto dto) {
        try {
            return ResponseEntity.ok(instructorService.assignMultipleCourses(instructorId, dto));
        } catch (StudentApiException ex) {
            return ResponseEntity
                    .badRequest()
                    .body(ex.getMessage()); 
        }
    }
    
    

}
