//package com.example.customermanagement.entity;
//
//import jakarta.persistence.*;
//import java.time.Instant;
//
//@Entity
//@Table (name = "customers")
//public class Customer{
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column (nullable = false , length = 120)
//    private String fullName;
//
//    // keep it unique and it field cannot be null
//    @Column (nullable = false , unique = true)
//    private String email;
//
//    // here field can be null or not null
//    @Column (length = 30)
//    private String phone;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getFullName(){
//        return fullName;
//    }
//
//    public void setFullName(String fullName){
//        this.fullName = fullName;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPhone(){
//        return phone;
//    }
//
//    public void setPhone(String phone){
//        this.phone = phone;
//    }
//
//
//}


package com.example.customermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    // No-argument constructor
    public Customer() {
    }

    // Parameterized constructor
    public Customer(String firstName,
                    String lastName,
                    String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
