package com.chennai.insurance.company.customer.Response;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class ApiResponse<T> {
	
	private HttpStatus statusCode;
	private String status;
	private  T data;
	
}
