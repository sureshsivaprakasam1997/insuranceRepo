package com.chennai.insurance.company.customer.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chennai.insurance.company.customer.entity.Policy;

@Repository
public interface PolicyRepo extends JpaRepository<Policy,Long> {
	
	public List<Policy>  findByCustomerId(Long id);

}
