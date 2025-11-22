package com.example.hibernate_demo.exception;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class StudentApiException extends RuntimeException {

	private String message;
	public String getMessage() {
		return message;
	}
}
