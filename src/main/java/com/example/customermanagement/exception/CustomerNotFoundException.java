//package com.example.customermanagement.exception;
//
//public class CustomerNotFoundException extends RuntimeException {
//    public CustomerNotFoundException(Long id) {
//        super("Customer not found with id: " + id);
//    }
//}

package com.example.customermanagement.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String message) {
        super(message);
    }
}