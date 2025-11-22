package com.tss.hibernateDemo.exception;

public class StudentApiException extends RuntimeException {

	private static final long serialVersionUID = 1L;

    public StudentApiException(String message) {
        super(message);
    }

    public StudentApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
