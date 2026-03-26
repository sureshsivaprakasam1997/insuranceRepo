package com.chennai.insurance.company.customer.dto;

import java.util.List;

public class CustomerPolicyResponseDTO {
	private String customerName;
	private String customerMail;
	private Long customerMobile;
	private String city;
	private Long customerId;
	private List<PolicyResponseDto> policies;
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerMail() {
		return customerMail;
	}
	public void setCustomerMail(String customerMail) {
		this.customerMail = customerMail;
	}
	public Long getCustomerMobile() {
		return customerMobile;
	}
	public void setCustomerMobile(Long customerMobile) {
		this.customerMobile = customerMobile;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public List<PolicyResponseDto> getPolicies() {
		return policies;
	}
	public void setPolicies(List<PolicyResponseDto> policies) {
		this.policies = policies;
	}
	public CustomerPolicyResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CustomerPolicyResponseDTO(String customerName, String customerMail, Long customerMobile, String city,
			Long customerId, List<PolicyResponseDto> policies) {
		super();
		this.customerName = customerName;
		this.customerMail = customerMail;
		this.customerMobile = customerMobile;
		this.city = city;
		this.customerId = customerId;
		this.policies = policies;
	}
	
	
	
}
