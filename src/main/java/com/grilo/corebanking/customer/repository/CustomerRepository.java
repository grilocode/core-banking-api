package com.grilo.corebanking.customer.repository;

import com.grilo.corebanking.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
