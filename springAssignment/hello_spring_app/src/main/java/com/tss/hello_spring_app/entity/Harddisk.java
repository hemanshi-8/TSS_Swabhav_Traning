package com.tss.hello_spring_app.entity;

import org.springframework.beans.factory.annotation.Value;

public class Harddisk {

	public Harddisk() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Value("90")
	private int capacity;
	
	public Harddisk(int capacity) {
		super();
		this.capacity = capacity;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
}
