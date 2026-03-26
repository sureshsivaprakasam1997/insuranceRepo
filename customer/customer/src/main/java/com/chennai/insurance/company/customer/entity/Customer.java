package com.chennai.insurance.company.customer.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cust")
public class Customer {
	//mandatory  getters setters two constructors
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;
	
	private String customerName;
	
	@Column(name = "mailId")
	private String customerMail;
	
	private Long customerMobile;
	private String city;



	public Long getCustomerId() {
		return customerId;
	}



	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}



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



	public Customer(String customerName, String customerMail, Long customerMobile, String city) {
		super();
		this.customerName = customerName;
		this.customerMail = customerMail;
		this.customerMobile = customerMobile;
		this.city = city;
	}



	

	public Customer() {
		super();
	}
	
	
	
	
	
	
	
	
	

}
