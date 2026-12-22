package com.example.customermanagement.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table (name = "customers")
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false , length = 120)
    private String fullName;

    // keep it unique and it field cannot be null
    @Column (nullable = false , unique = true)
    private String email;

    // here field can be null or not null
    @Column (length = 30)
    private String phone;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName(){
        return fullName;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }


//    @column (nullable = false , updatable = false)
//    private Instant createdAt;
//
//    @PrePersist
//    void onCreate() {
//        this.createdAt = Instant.now();
//    }
//

}