package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Customer;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;








public interface CustomerRepository extends JpaRepository<Customer, Long> {
	
	List<Customer> findByNameContainingIgnoreCase(String name);
	
	List<Customer> findTop5ByNameContainingIgnoreCase(String name);


	List<Customer> findByPhoneContaining(String phone);
	Page<Customer> findByNameContainingIgnoreCaseOrPhoneContaining(
            String name,
            String phone,
            Pageable pageable
    );
}
