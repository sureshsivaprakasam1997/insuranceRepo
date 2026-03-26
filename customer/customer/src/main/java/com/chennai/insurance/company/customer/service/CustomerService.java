package com.chennai.insurance.company.customer.service;

import java.util.List;

import com.chennai.insurance.company.customer.Exception.ResourceNotFoundException;
import com.chennai.insurance.company.customer.dto.CustomerPolicyResponseDTO;
import com.chennai.insurance.company.customer.dto.CustomerRequestDTO;
import com.chennai.insurance.company.customer.dto.CustomerResponseDTO;
import com.chennai.insurance.company.customer.entity.Customer;

public interface CustomerService  {
	
	public CustomerResponseDTO saveCustomer(CustomerRequestDTO cust);
	
	public CustomerPolicyResponseDTO getByCustomerId(Long customerId) throws ResourceNotFoundException ;
	
	public List<CustomerResponseDTO> getAllCustomer();
	
	public Customer updateAllCustomer(Long customerId,Customer newCustomer);
	
	public List<Customer> getCustomersByName(String name);

}
