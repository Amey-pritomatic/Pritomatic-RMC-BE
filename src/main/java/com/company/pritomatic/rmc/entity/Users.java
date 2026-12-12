package com.company.pritomatic.rmc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid")
    private Long uid;

    @Column(name = "fname", length = 100, nullable = false)
    private String fname;

    @Column(name = "lname", length = 100, nullable = false)
    private String lname;

    @Column(name = "username", length = 100, nullable = false, unique = true)
    private String username;

    @Column(name = "email", length = 150, nullable = false, unique = true)
    private String email;

    @Column(name = "password", length = 255, nullable = false)
    private String password;

    @Column(name = "mobile_number", length = 20)
    private String mobileNumber;

    @Column(name = "role", length = 50, nullable = false)
    private String role;
}
