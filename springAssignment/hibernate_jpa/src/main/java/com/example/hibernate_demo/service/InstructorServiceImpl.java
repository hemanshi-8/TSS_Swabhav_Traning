package com.example.hibernate_demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hibernate_demo.dto.AssignCoursesRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorRequestDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;
import com.example.hibernate_demo.entity.Course;
import com.example.hibernate_demo.entity.Instructor;
import com.example.hibernate_demo.exception.StudentApiException;
import com.example.hibernate_demo.repository.CourseRepository;
import com.example.hibernate_demo.repository.InstructorRepository;

@Service
public class InstructorServiceImpl implements InstructorService {
	
	@Autowired
	InstructorRepository instructorRepository;
	
	@Autowired
	CourseRepository courseRepository;
	
	@Autowired
	private ModelMapper mapper;
	
	
	@Override
	public InstructorResponseDto addNewInstructor(InstructorRequestDto dto) 
	{
		Instructor instructor = mapper.map(dto,Instructor.class);
		Instructor savedInstructor = instructorRepository.save(instructor);
		
		return mapper.map(savedInstructor, InstructorResponseDto.class);
	}


	@Override
	public InstructorResponseDto assignCourse(long instructorId, long courseId) {
		Instructor instructor = instructorRepository.findById(instructorId).orElseThrow(()-> new StudentApiException("instructor not found"));
		List<Course> dbCourses = instructor.getCourse();
		
		Course course = courseRepository.findById(courseId).orElseThrow(()-> new StudentApiException("Course not found"));
		
		course.setInstructor(instructor);
		Course updatedCourse = courseRepository.save(course);
		dbCourses.add(updatedCourse);
		instructor.setCourse(dbCourses);
		Instructor updatedInstructor = instructorRepository.save(instructor);
		
		
		return mapper.map(updatedInstructor, InstructorResponseDto.class);
	}
	
	 @Override
	    public List<InstructorResponseDto> getAllInstructors() {
	        List<Instructor> instructors = instructorRepository.findAll();
	        return instructors.stream()
	                .map(instructor -> mapper.map(instructor, InstructorResponseDto.class))
	                .collect(Collectors.toList());
	    }
	 
	 @Override
	    public List<CourseResponseDto> getCoursesByInstructorId(long instructorId) {
	        Instructor instructor = instructorRepository.findById(instructorId)
	                .orElseThrow(() -> new StudentApiException("Instructor Not Found"));

	        return instructor.getCourse().stream()
	                .map(course -> mapper.map(course, CourseResponseDto.class))
	                .collect(Collectors.toList());
	    }
	 
	 @Override
	    public void removeCourseFromInstructor(long instructorId, long courseId) {
	        Instructor instructor = instructorRepository.findById(instructorId)
	                .orElseThrow(() -> new StudentApiException("Instructor Not Found"));

	        Course course = courseRepository.findById(courseId)
	                .orElseThrow(() -> new StudentApiException("Course Not Found"));

	        if (course.getInstructor() == null || course.getInstructor().getInstructorId() != instructorId) {
	            throw new StudentApiException("This course is not assigned to the given instructor");
	        }

	        course.setInstructor(null);
	        courseRepository.save(course);

	        instructor.getCourse().remove(course);
	        instructorRepository.save(instructor);
	    }

	 @Override
	 public InstructorResponseDto assignMultipleCourses(long instructorId, AssignCoursesRequestDto dto) {
	     Instructor instructor = instructorRepository.findById(instructorId)
	             .orElseThrow(() -> new StudentApiException("Instructor not found"));

	     List<String> conflicts = new ArrayList<>();

	     List<Course> courses = dto.getCourseIds().stream()
	             .map(courseId -> {
	                 Course course = courseRepository.findById(courseId)
	                         .orElseThrow(() -> new StudentApiException("Course not found with id: " + courseId));

	                 if (course.getInstructor() != null) {
	                     conflicts.add("Course with id " + courseId + 
	                                   " is already assigned to instructor: " + 
	                                   course.getInstructor().getName());
	                 }
	                 return course;
	             })
	             .toList();

	     if (!conflicts.isEmpty()) {
	         throw new StudentApiException(String.join(" | ", conflicts));
	     }

	     for (Course course : courses) {
	         course.setInstructor(instructor);
	         courseRepository.save(course);
	     }

	     instructor.getCourse().addAll(courses);
	     Instructor updatedInstructor = instructorRepository.save(instructor);

	     return mapper.map(updatedInstructor, InstructorResponseDto.class);
	 }


}
