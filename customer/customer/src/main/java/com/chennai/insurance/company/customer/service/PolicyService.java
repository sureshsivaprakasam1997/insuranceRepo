package com.chennai.insurance.company.customer.service;

import java.util.List;

import com.chennai.insurance.company.customer.dto.PolicyRequestDto;
import com.chennai.insurance.company.customer.dto.PolicyResponseDto;

public interface PolicyService {
	
	PolicyResponseDto savePolicy(PolicyRequestDto dto);
	
	List<PolicyResponseDto> getpoliciesByCustomerId(Long id);
}
