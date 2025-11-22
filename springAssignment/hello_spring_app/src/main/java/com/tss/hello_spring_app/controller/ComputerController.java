package com.tss.hello_spring_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hello_spring_app.entity.Computer;
import com.tss.hello_spring_app.entity.Harddisk;

@RestController
@RequestMapping("/app")
public class ComputerController {
	
	@Autowired
	private Computer computer;
	@Autowired
	private Harddisk harddisk;
	
	@GetMapping("/computer")
	public Computer getComputer() {
		return computer;
	}
	
	@GetMapping("/harddisk")
	public Harddisk getHarddisk() {
		return harddisk;
	}
}
