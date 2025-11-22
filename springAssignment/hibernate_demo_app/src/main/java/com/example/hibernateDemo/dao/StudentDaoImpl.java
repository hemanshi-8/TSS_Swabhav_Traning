package com.example.hibernateDemo.dao;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.hibernateDemo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class StudentDaoImpl implements StudentDao{

	@Autowired
	public EntityManager manager;
	
	@Override
	@Transactional
	public Student addNewStudent(Student student) {
		// TODO Auto-generated method stub
		return manager.merge(student);
	}

	@Override
	public List <Student> readAllStudent() {
		//JPQL 
		TypedQuery<Student> query = manager.createQuery("select s from Student s" , Student.class);
		List<Student> dbStudents = query.getResultList();
		return dbStudents;
	}

	@Override
	public Student readStudentById(int studentId) {
		// TODO Auto-generated method stub
		return manager.find(Student.class, studentId);
	}

	@Override
	public Student readAStudentByRollnumber(int rollNumber) {
	    try {
	        return manager.createQuery(
	                "SELECT s FROM Student s WHERE s.rollNumber = :rollNumber", Student.class)
	                .setParameter("rollNumber", rollNumber)
	                .getSingleResult();
	    } catch (NoResultException e) {
	        return null; // or throw custom exception
	    }
	}
	
	
	@Override
	public Student readAStudentByName(String firstName, String lastName) {
	    try {
	        return manager.createQuery(
	                "SELECT s FROM Student s WHERE s.firstName = :firstName AND s.lastName = :lastName",
	                Student.class)
	                .setParameter("firstName", firstName)
	                .setParameter("lastName", lastName)
	                .getSingleResult();
	    } catch (NoResultException e) {
	        return null;
	    }
	}
	
}
