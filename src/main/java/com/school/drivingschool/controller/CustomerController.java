package com.school.drivingschool.controller;

import com.school.drivingschool.model.Customer;
import com.school.drivingschool.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/customers")
    public Object addCustomer(@RequestBody Customer customer){
        System.out.println("Coming here: add customer");
        return customerService.saveCustomer(customer);
    }
}
