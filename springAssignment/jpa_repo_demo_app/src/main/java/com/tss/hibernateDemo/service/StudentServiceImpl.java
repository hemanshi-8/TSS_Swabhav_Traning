package com.tss.hibernateDemo.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tss.hibernateDemo.dto.StudentRequestDto;
import com.tss.hibernateDemo.dto.StudentResponseDto;
import com.tss.hibernateDemo.dto.StudentResponsePage;
import com.tss.hibernateDemo.entity.Student;
import com.tss.hibernateDemo.exception.StudentApiException;
import com.tss.hibernateDemo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<StudentResponseDto> readAllStudent() {
        List<Student> students = studentRepository.findAll();

        if (students == null || students.isEmpty()) {
            throw new StudentApiException("No students found in the database.");
        } else {
            List<StudentResponseDto> responses = new ArrayList<>();
            for (Student student : students) {
                StudentResponseDto dto = mapper.map(student, StudentResponseDto.class);
                responses.add(dto);
            }
            return responses;
        }
    }

    @Override
    public StudentResponseDto addNewStudent(StudentRequestDto studentRequestDto) {
        if (studentRequestDto == null) {
            throw new StudentApiException("Student request cannot be null.");
        } else if (studentRequestDto.getFirstName() == null || studentRequestDto.getFirstName().isEmpty()) {
            throw new StudentApiException("First name is required to add a student.");
        } else if (studentRequestDto.getEmail() == null || studentRequestDto.getEmail().isEmpty()) {
            throw new StudentApiException("Email is required to add a student.");
        } else {
            Student student = mapper.map(studentRequestDto, Student.class);
            Student saved = studentRepository.save(student);
            return mapper.map(saved, StudentResponseDto.class);
        }
    }

    @Override
    public StudentResponsePage readAllStudents(int pageNo, int pageSize) {
        if (pageNo < 0) {
            throw new StudentApiException("Page number cannot be negative.");
        } else if (pageSize <= 0) {
            throw new StudentApiException("Page size must be greater than zero.");
        } else {
            Pageable pageable = PageRequest.of(pageNo, pageSize);
            Page<Student> studentPage = studentRepository.findAll(pageable);

            if (studentPage.isEmpty()) {
                throw new StudentApiException("No students available for the given page request.");
            } else {
                List<StudentResponseDto> dtoList = new ArrayList<>();
                for (Student student : studentPage.getContent()) {
                    StudentResponseDto dto = mapper.map(student, StudentResponseDto.class);
                    dtoList.add(dto);
                }

                StudentResponsePage response = new StudentResponsePage();
                response.setContents(dtoList);
                response.setTotalElements(studentPage.getTotalElements());
                response.setSize(studentPage.getSize());
                response.setPageNo(studentPage.getNumber());
                response.setTotalPages(studentPage.getTotalPages());
                response.setLastPage(studentPage.isLast());

                return response;
            }
        }
    }

    @Override
    public List<Student> readStudentByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new StudentApiException("Name parameter cannot be null or empty.");
        } else {
            List<Student> students = studentRepository.findByFirstName(name);
            if (students.isEmpty()) {
                throw new StudentApiException("No student found with name: " + name);
            } else {
                return students;
            }
        }
    }
}
