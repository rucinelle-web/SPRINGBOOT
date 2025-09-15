package com.inaf.CRud_Example.Customer.infrastructure;

import com.inaf.CRud_Example.Customer.application.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
