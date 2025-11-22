package com.tss.hello_spring_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tss.hello_spring_app.entity.Computer;
import com.tss.hello_spring_app.entity.Department;
import com.tss.hello_spring_app.entity.Employee;
import com.tss.hello_spring_app.entity.Harddisk;

@Configuration
public class AppConfig {
	
	@Bean
	Computer computer() {
		return new Computer();
	}
	
	@Bean
	Harddisk harddisk() {
		return new Harddisk();
	}

	@Bean
	Employee employee()
	{
		return new Employee();
		
	}
	
	@Bean
	Department department() {
		return new Department();
	}
}
