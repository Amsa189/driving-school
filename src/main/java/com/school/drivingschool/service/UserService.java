package com.school.drivingschool.service;

import com.auth0.jwt.algorithms.Algorithm;
import com.school.drivingschool.model.Customer;
import com.school.drivingschool.model.ErrorResponse;
import com.school.drivingschool.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final CustomerRepository customerRepository;

    public Object login(Customer user){
        List<Customer> userFromDb = customerRepository.findByEmail(user.getEmail());
        if(userFromDb ==null || userFromDb.isEmpty()){
            ErrorResponse response = new ErrorResponse();
            response.setErrorCode("4");
            response.setErrorResponse("User does not exist. Please register and try to login");
            return response;
        }
        else if(!userFromDb.get(0).getPassword().equals(user.getPassword())){
            ErrorResponse response = new ErrorResponse();
            response.setErrorCode("5");
            response.setErrorResponse("Password does not match");
            return response;
        }

        Algorithm algorithm = Algorithm.HMAC256("DRIVE");
        String jwt = JWT.create()
                .withClaim("username", user.getEmail())
                .withClaim("email", user.getEmail())
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + 86400000)) // 1 day
                .sign(algorithm);
        return "{\"jwtToken\":"+"\""+jwt+"\"}";
    }
}
