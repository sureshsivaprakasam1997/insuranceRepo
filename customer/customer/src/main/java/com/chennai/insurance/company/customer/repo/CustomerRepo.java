package com.chennai.insurance.company.customer.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chennai.insurance.company.customer.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long>{
	public List<Customer> findByCustomerNameStartsWith(String name);
}
