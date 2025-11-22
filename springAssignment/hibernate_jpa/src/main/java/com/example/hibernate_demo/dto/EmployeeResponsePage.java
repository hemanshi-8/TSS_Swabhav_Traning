package com.example.hibernate_demo.dto;
import java.util.List;

import com.example.hibernate_demo.entity.Employee;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeResponsePage {
	
	private List<Employee> contents;
	private long totalElements;
	private int size;
	private boolean isLastPage;
	private int totalPages;

}
