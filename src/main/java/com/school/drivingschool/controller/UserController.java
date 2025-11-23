package com.school.drivingschool.controller;

import com.school.drivingschool.model.Customer;
import com.school.drivingschool.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public Object login(@RequestBody Customer customer){
        return userService.login(customer);
    }
}
