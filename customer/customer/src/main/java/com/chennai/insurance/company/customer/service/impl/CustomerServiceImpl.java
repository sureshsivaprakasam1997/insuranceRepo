package com.chennai.insurance.company.customer.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chennai.insurance.company.customer.Exception.ResourceNotFoundException;
import com.chennai.insurance.company.customer.dto.CustomerPolicyResponseDTO;
import com.chennai.insurance.company.customer.dto.CustomerRequestDTO;
import com.chennai.insurance.company.customer.dto.CustomerResponseDTO;
import com.chennai.insurance.company.customer.dto.PolicyResponseDto;
import com.chennai.insurance.company.customer.entity.Customer;
import com.chennai.insurance.company.customer.repo.CustomerRepo;
import com.chennai.insurance.company.customer.service.CustomerService;
import com.chennai.insurance.company.customer.service.PolicyService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepo repo;
	
	@Autowired
	private PolicyService policyService;

	public CustomerResponseDTO saveCustomer(CustomerRequestDTO cust) {
		Customer customer = new Customer(cust.getCustomerName(), cust.getCustomerMail(), cust.getCustomerMobile(),
				cust.getCity());

		Customer saved = repo.save(customer);
		CustomerResponseDTO dtoResponse = new CustomerResponseDTO(saved.getCustomerName(), saved.getCustomerMail(),
				saved.getCustomerMobile(), saved.getCity(),saved.getCustomerId());
		
		return dtoResponse;

	}

	public CustomerPolicyResponseDTO getByCustomerId(Long customerId) throws ResourceNotFoundException {
		Customer saved =repo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Resource not found with customerId: " + customerId));

		List<PolicyResponseDto> getpoliciesByCustomerId = policyService.getpoliciesByCustomerId(customerId);
		
		CustomerPolicyResponseDTO dtoResponse = new CustomerPolicyResponseDTO(saved.getCustomerName(), saved.getCustomerMail(),
				saved.getCustomerMobile(), saved.getCity(),saved.getCustomerId(),getpoliciesByCustomerId);
		
		return dtoResponse;
	}

	@Override
	public List<CustomerResponseDTO> getAllCustomer() {
		List<Customer> lists= repo.findAll();
		List<CustomerResponseDTO> dtoLists=new ArrayList<>();
		for(Customer saved:lists) {
			CustomerResponseDTO dtoResponse = new CustomerResponseDTO(saved.getCustomerName(), saved.getCustomerMail(),
					saved.getCustomerMobile(), saved.getCity(),saved.getCustomerId());
			dtoLists.add(dtoResponse);
		}
		
		return dtoLists;
	}

	@Override
	public Customer updateAllCustomer(Long customerId, Customer newCustomer) {

		Customer customer = repo.findById(customerId).get();

		customer.setCustomerMail(newCustomer.getCustomerMail());
		customer.setCustomerMobile(newCustomer.getCustomerMobile());
		return repo.save(customer);
	}

	@Override
	public List<Customer> getCustomersByName(String name) {
		return repo.findByCustomerNameStartsWith(name);
	}

}
