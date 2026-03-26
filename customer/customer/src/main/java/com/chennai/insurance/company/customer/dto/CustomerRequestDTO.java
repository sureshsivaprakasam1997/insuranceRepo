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
public class CustomerRequestDTO {

	private String customerName;

	private String customerMail;

	private Long customerMobile;
	private String city;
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
	public CustomerRequestDTO(String customerName, String customerMail, Long customerMobile, String city) {
		super();
		this.customerName = customerName;
		this.customerMail = customerMail;
		this.customerMobile = customerMobile;
		this.city = city;
	}
	public CustomerRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

}
