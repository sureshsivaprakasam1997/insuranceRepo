package com.chennai.insurance.company.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chennai.insurance.company.customer.Exception.ResourceNotFoundException;
import com.chennai.insurance.company.customer.Response.ApiResponse;
import com.chennai.insurance.company.customer.dto.CustomerPolicyResponseDTO;
import com.chennai.insurance.company.customer.dto.CustomerRequestDTO;
import com.chennai.insurance.company.customer.dto.CustomerResponseDTO;
import com.chennai.insurance.company.customer.entity.Customer;
import com.chennai.insurance.company.customer.service.CustomerService;

@RestController
@RequestMapping("api/cust")
public class CustomerController {

	@Autowired
	private CustomerService service;
	
	@PostMapping("/saveCustomer")
	public ApiResponse<CustomerResponseDTO> saveCustomer(@RequestBody CustomerRequestDTO cust) {
		CustomerResponseDTO customer=service.saveCustomer(cust);
		System.out.println(customer.toString());
		return new ApiResponse<>(HttpStatus.OK,
				"Customer created ",customer);
		
	}
	@GetMapping("/getByCustomerId/{id}")
	public ApiResponse<CustomerPolicyResponseDTO> getByCustomerId(@PathVariable(name = "id") Long customerId) throws ResourceNotFoundException {
		CustomerPolicyResponseDTO customer=service.getByCustomerId(customerId);
	    return new ApiResponse<>(HttpStatus.FOUND,
	    		"Customer exists",
	    		customer);
//		return service.getByCustomerId(customerId);
	}
	
	@GetMapping("/getAllCustomers")
	public ApiResponse<List<CustomerResponseDTO>> getAllCustomer() {
		List<CustomerResponseDTO> list= service.getAllCustomer();
		return new ApiResponse<>(HttpStatus.OK,
	    		"Fetching Customers",
	    		list);
	}
	
//	
//	@PutMapping("/updateAllCustomer/{customerId}")
//	public Customer updateAllCustomer(@PathVariable Long customerId, @RequestBody Customer newCustomer) {
//		return service.updateAllCustomer(customerId, newCustomer);
//	}
//	
//	
//	@GetMapping("/getCustomersByName/{name}")
//	//get list of customers who starts with given name
//	public ApiResponse<List<Customer>> getCustomersByName(
//			@PathVariable(name = "name") String name) {
//		List<Customer> customersList=service.getCustomersByName(name);
//		return new ApiResponse<>(HttpStatus.OK,
//	    		"Fetching Customers", customersList);
//	}
	
}
