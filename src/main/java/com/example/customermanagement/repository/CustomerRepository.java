//package com.example.customermanagement.repository;
//
//import com.example.customermanagement.entity.Customer;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface CustomerRepository extends JpaRepository<Customer, Long> {
//    boolean existsByEmail(String email);
//    boolean existsByEmailAndIdNot(String email, Long id);
//}




package com.example.customermanagement.repository;

import com.example.customermanagement.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);

    boolean existsByEmail(String email);

}

