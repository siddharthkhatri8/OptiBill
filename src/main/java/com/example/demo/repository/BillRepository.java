package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Bill;
import java.util.List;
import com.example.demo.entity.Customer;
import java.time.LocalDate;







public interface BillRepository extends JpaRepository<Bill, Long> {
	List<Bill> findByCustomer(Customer customer);
	List<Bill> findByCustomerOrderByBillDateDesc(Customer customer);
	List<Bill> findByBillDate(LocalDate date);

}

