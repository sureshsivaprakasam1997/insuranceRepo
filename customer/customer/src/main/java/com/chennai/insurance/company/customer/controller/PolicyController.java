package com.chennai.insurance.company.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chennai.insurance.company.customer.Response.ApiResponse;
import com.chennai.insurance.company.customer.dto.PolicyRequestDto;
import com.chennai.insurance.company.customer.dto.PolicyResponseDto;
import com.chennai.insurance.company.customer.service.PolicyService;

@RestController
@RequestMapping("/api/policy")
public class PolicyController {
	@Autowired
	PolicyService service;
	
	@PostMapping("/savePolicy")
	public ApiResponse<PolicyResponseDto> savePolicy(@RequestBody PolicyRequestDto dto){
		PolicyResponseDto save = service.savePolicy(dto);
		return new ApiResponse<>(HttpStatus.OK, "Policy Saved", save);
	}
	
	
}
