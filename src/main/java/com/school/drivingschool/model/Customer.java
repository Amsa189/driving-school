package com.school.drivingschool.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false)
    private String name;
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String mobile;
    private String mobile1;
    private String address;
    private Integer pincode;
    private Integer age;
    private String dob;
    @Column(name="gov_id")
    private String govId;

}
