package com.tss.hello_spring_app.entity;

import org.springframework.beans.factory.annotation.Value;

public class Department {

	@Value("Information & Technology")
	private String  departname ;

	
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getDepartname() {
		return departname;
	}

	public void setDepartname(String departname) {
		this.departname = departname;
	}

	public Department(String departname) {
		super();
		this.departname = departname;
	}
		
}
