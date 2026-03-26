package com.chennai.insurance.company.customer.gobalExceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.chennai.insurance.company.customer.Exception.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandling {
	
	@ExceptionHandler(exception = ResourceNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
		return ResponseEntity.internalServerError().body(ex.fillInStackTrace().toString());
	}

}
