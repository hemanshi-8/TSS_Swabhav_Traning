package com.example.hibernate_demo.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hibernate_demo.dto.CourseRequestDto;
import com.example.hibernate_demo.dto.CourseResponseDto;
import com.example.hibernate_demo.dto.InstructorResponseDto;
import com.example.hibernate_demo.entity.Course;
import com.example.hibernate_demo.entity.Instructor;
import com.example.hibernate_demo.exception.StudentApiException;
import com.example.hibernate_demo.repository.CourseRepository;
import com.example.hibernate_demo.repository.InstructorRepository;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseRepository courseRepository;
	@Autowired
	private InstructorRepository instructorRepository;
	@Autowired
	private ModelMapper mapper;
	@Override
	public CourseResponseDto addNewCourse(CourseRequestDto dto) {
		Course course = mapper.map(dto, Course.class);
		Course dbcourse = courseRepository.save(course);
		return mapper.map(dbcourse, CourseResponseDto.class);
	}
	
	@Override
	public CourseResponseDto assignInstructor(long courseId, long instructorId) {
		Course course = courseRepository.findById(courseId).orElseThrow(()-> new StudentApiException("Course Not Found"));
		
		Instructor instructor = instructorRepository.findById(instructorId).orElseThrow(()-> new StudentApiException("Instructor Not Found"));
		
		course.setInstructor(instructor);
		instructor.getCourse().add(course);
		Course updatedCourse = courseRepository.save(course);
		return mapper.map(updatedCourse, CourseResponseDto.class);
	}
	
	@Override
    public InstructorResponseDto getInstructorByCourseId(long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new StudentApiException("Course Not Found"));

        Instructor instructor = course.getInstructor();
        if (instructor == null) {
            throw new StudentApiException("No Instructor assigned to this Course");
        }

        return mapper.map(instructor, InstructorResponseDto.class);
    }
	
	@Override
	public CourseResponseDto updateCourseFees(long courseId, double newFee) {
	    Course course = courseRepository.findById(courseId)
	            .orElseThrow(() -> new StudentApiException("Course not found"));

	    course.setFees(newFee);   
	    Course updated = courseRepository.save(course);

	    return mapper.map(updated, CourseResponseDto.class);
	}

	

}
