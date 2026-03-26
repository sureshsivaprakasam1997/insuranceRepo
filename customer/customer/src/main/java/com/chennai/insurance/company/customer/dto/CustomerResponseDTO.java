package com.chennai.insurance.company.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDTO {

	private String customerName;

	private String customerMail;

	private Long customerMobile;
	private String city;
	private Long customerId;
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
	public CustomerResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CustomerResponseDTO(String customerName, String customerMail, Long customerMobile, String city,
			Long customerId) {
		super();
		this.customerName = customerName;
		this.customerMail = customerMail;
		this.customerMobile = customerMobile;
		this.city = city;
		this.customerId = customerId;
	}

}
