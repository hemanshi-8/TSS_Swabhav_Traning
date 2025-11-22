package com.example.hibernateDemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hibernateDemo.dao.StudentDao;
import com.example.hibernateDemo.entity.Student;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentDao studentDao;
	
	@Override
	public Student addNewStudent(Student student) {
		// TODO Auto-generated method stub
		return studentDao.addNewStudent(student);
	}

	@Override
	public List<Student> readAllStudent() {
		// TODO Auto-generated method stub
		return studentDao.readAllStudent();
	}

	@Override
	public Student readStudentById(int studentId) {
		// TODO Auto-generated method stub
		return studentDao.readStudentById(studentId);
	}

	@Override
	public Student readAStudentByRollnumber(int rollNumber) {
		// TODO Auto-generated method stub
		return studentDao.readAStudentByRollnumber(rollNumber);
	}


    @Override
    public Student readAStudentByName(String firstName, String lastName) {
        return studentDao.readAStudentByName(firstName, lastName);
    }
	
}
