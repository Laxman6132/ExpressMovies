package com.example.MovieExpress.Services;

import com.example.MovieExpress.models.Customer;
import com.example.MovieExpress.repositories.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserFromSecurity {
    @Autowired
    CustomerRepo customerRepo;
    public Customer userDetail(){
        String Username = SecurityContextHolder.getContext().getAuthentication().getName().trim();
        Customer customer = customerRepo.findByUsername(Username).orElseThrow();
        return customer;
    }
}
