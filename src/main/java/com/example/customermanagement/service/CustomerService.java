//package com.example.customermanagement.service;
//
//import com.example.customermanagement.entity.Customer;
//import com.example.customermanagement.exception.CustomerNotFoundException;
//import com.example.customermanagement.exception.DuplicateEmailException;
//import com.example.customermanagement.repository.CustomerRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@Transactional(readOnly = true)
//public class CustomerService {
//
//    private final CustomerRepository customerRepository;
//
//    public CustomerService(CustomerRepository customerRepository) {
//        this.customerRepository = customerRepository;
//    }
//
//    @Transactional
//    public Customer createCustomer(String fullName, String email, String phone) {
//        if (customerRepository.existsByEmail(email)) {
//            throw new DuplicateEmailException(email);
//        }
//        Customer customer = new Customer();
//        customer.setFullName(fullName);
//        customer.setEmail(email);
//        customer.setPhone(phone);
//        return customerRepository.save(customer);
//    }
//
//    public List<Customer> getAllCustomers() {
//        return customerRepository.findAll();
//    }
//
//    public Customer getCustomerById(Long id) {
//        return customerRepository.findById(id)
//                .orElseThrow(() -> new CustomerNotFoundException(id));
//    }
//
//    @Transactional
//    public Customer updateCustomer(Long id, String fullName, String email, String phone) {
//        Customer existing = getCustomerById(id);
//        if (customerRepository.existsByEmailAndIdNot(email, id)) {
//            throw new DuplicateEmailException(email);
//        }
//        existing.setFullName(fullName);
//        existing.setEmail(email);
//        existing.setPhone(phone);
//        return customerRepository.save(existing);
//    }
//
//    @Transactional
//    public void deleteCustomer(Long id) {
//        Customer existing = getCustomerById(id);
//        customerRepository.delete(existing);
//    }
//}


package com.example.customermanagement.service;

import com.example.customermanagement.entity.Customer;
import com.example.customermanagement.exception.CustomerNotFoundException;
import com.example.customermanagement.exception.DuplicateEmailException;
import com.example.customermanagement.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    // Constructor Injection
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Create Customer
    public Customer createCustomer(Customer customer) {

        // Step 1: Check whether email already exists
        boolean emailExists =
                customerRepository.existsByEmail(customer.getEmail());

        // Step 2: If email exists, throw exception
        if (emailExists) {
            throw new DuplicateEmailException(
                    "Email already exists: " + customer.getEmail()
            );
        }

        // Step 3: If email is unique, save customer
        return customerRepository.save(customer);
    }

    // Get All Customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get Customer By ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        )
                );
    }

    // Delete Customer
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    // Update Customer
    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        )
                );

        existingCustomer.setFirstName(updatedCustomer.getFirstName());
        existingCustomer.setLastName(updatedCustomer.getLastName());
        existingCustomer.setEmail(updatedCustomer.getEmail());

        return customerRepository.save(existingCustomer);
    }
}
