package com.school.drivingschool.service;

import com.school.drivingschool.model.Customer;
import com.school.drivingschool.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.school.drivingschool.model.ErrorResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Object saveCustomer(Customer customer){
        System.out.println("printing customer:: "+customer.toString());
        List<Customer> existingCustomer = customerRepository.findByMobile(customer.getMobile());

        if(existingCustomer != null && !existingCustomer.isEmpty()){
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setErrorCode("1");
            errorResponse.setErrorResponse("Phone number already exists. Please use a different number");
            return errorResponse;
        }
        existingCustomer = customerRepository.findByEmail(customer.getEmail());
        if(existingCustomer != null && !existingCustomer.isEmpty()){
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setErrorCode("2");
            errorResponse.setErrorResponse("Email already exists. Please use a different email");
            return errorResponse;
        }
        return customerRepository.save(customer);
    }
}
