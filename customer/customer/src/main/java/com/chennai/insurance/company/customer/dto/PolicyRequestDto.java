package com.chennai.insurance.company.customer.dto;

import java.time.LocalDate;

import com.chennai.insurance.company.customer.entity.Customer;

public class PolicyRequestDto {
	private String policyType;
	private Double premiumAmount;
	private LocalDate startDate;
	private LocalDate endDate;
	private Long customerId;
	
	
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public PolicyRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getPolicyType() {
		return policyType;
	}
	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}
	public Double getPremiumAmount() {
		return premiumAmount;
	}
	public void setPremiumAmount(Double premiumAmount) {
		this.premiumAmount = premiumAmount;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public PolicyRequestDto(String policyType, Double premiumAmount, LocalDate startDate, LocalDate endDate,
			Long customerId) {
		super();
		this.policyType = policyType;
		this.premiumAmount = premiumAmount;
		this.startDate = startDate;
		this.endDate = endDate;
		this.customerId = customerId;
	}
	
	
	
	
}
