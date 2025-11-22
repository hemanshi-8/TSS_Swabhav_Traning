package com.tss.hibernateDemo.error;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class ResponseError {

	private int status;
	private long timestamp;
	private String message;
	
}
