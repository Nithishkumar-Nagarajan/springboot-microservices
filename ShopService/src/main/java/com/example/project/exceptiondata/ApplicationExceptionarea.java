package com.example.project.exceptiondata;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationExceptionarea {

	@ExceptionHandler(unwantednameexception.class)
	public ResponseEntity<String> unwantedname(unwantednameexception e) {

	    return new ResponseEntity<>(
	            e.getMessage(),
	            HttpStatus.BAD_REQUEST
	    );		
	}
}
