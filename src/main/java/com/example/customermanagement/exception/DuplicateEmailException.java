//package com.example.customermanagement.exception;
//
//public class DuplicateEmailException extends RuntimeException {
//    public DuplicateEmailException(String email) {
//        super("Email already in use: " + email);
//    }
//}

package com.example.customermanagement.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String message) {
        super(message);
    }
}