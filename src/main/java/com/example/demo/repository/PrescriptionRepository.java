package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Prescription;
import java.util.List;
import com.example.demo.entity.Customer;
import java.util.Optional;
import java.time.LocalDate;



public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
	
	List<Prescription> findByCustomer(Customer customer);
	List<Prescription> findByCustomerOrderByPrescriptionDateDesc(Customer customer);
	List<Prescription> findTop2ByCustomerOrderByPrescriptionDateDesc(Customer customer);
	List<Prescription> findByCustomerOrderByPrescriptionDateDesc(Customer customer);
	List<Prescription> findAll();
	Optional<Prescription> findTopByCustomerOrderByPrescriptionDateDesc(Customer customer);
	List<Prescription> findByPrescriptionDateBefore(LocalDate date);





}
