package com.chennai.insurance.company.customer.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chennai.insurance.company.customer.Exception.ResourceNotFoundException;
import com.chennai.insurance.company.customer.dto.PolicyRequestDto;
import com.chennai.insurance.company.customer.dto.PolicyResponseDto;
import com.chennai.insurance.company.customer.repo.CustomerRepo;
import com.chennai.insurance.company.customer.repo.PolicyRepo;
import com.chennai.insurance.company.customer.entity.Customer;
import com.chennai.insurance.company.customer.entity.Policy;
import com.chennai.insurance.company.customer.service.PolicyService;

@Service
public class PolicyServiceImpl implements PolicyService{
	@Autowired
	PolicyRepo repo;
	
	@Autowired
	CustomerRepo cRepo;

	@Override
	public PolicyResponseDto savePolicy(PolicyRequestDto dto) {
		
		Policy policy=new Policy(dto.getPolicyType(),dto.getPremiumAmount(), 
				dto.getStartDate(), dto.getEndDate(),dto.getCustomerId() );
		
		Policy saved=repo.save(policy);
		
		PolicyResponseDto dtoResponse = new PolicyResponseDto(saved.getPolicyType(),saved.getPremiumAmount(), 
				saved.getStartDate(), saved.getEndDate(),saved.getCustomerId(),saved.getPolicyId());
		
		return dtoResponse;
		
	}

	@Override
	public List<PolicyResponseDto> getpoliciesByCustomerId(Long id) {
		List<Policy> byCustomerId = repo.findByCustomerId(id);
		List<PolicyResponseDto> dtoLists=new ArrayList<PolicyResponseDto>();
		for(Policy saved:byCustomerId) {
			PolicyResponseDto obj=new PolicyResponseDto(saved.getPolicyType(),saved.getPremiumAmount(), 
					saved.getStartDate(), saved.getEndDate(),saved.getCustomerId(),saved.getPolicyId());
			dtoLists.add(obj);
		}
		
		return dtoLists;
	}
	
	
	
	
}
