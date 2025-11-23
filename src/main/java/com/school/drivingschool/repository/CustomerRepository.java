package com.school.drivingschool.repository;

import com.school.drivingschool.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    public List<Customer> findByMobile(String mobile);

    public List<Customer> findByEmail(String mobile);
}
