package com.fixplus.garageapp.repository;

import com.fixplus.garageapp.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}