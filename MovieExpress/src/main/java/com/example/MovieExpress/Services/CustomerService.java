package com.example.MovieExpress.Services;

import com.example.MovieExpress.models.Customer;
import com.example.MovieExpress.models.Movie;
import com.example.MovieExpress.repositories.CustomerRepo;
import com.example.MovieExpress.repositories.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepo customerRepo;
    @Autowired
    MovieRepo movieRepo;
    @Autowired
    UserFromSecurity userFromSecurity;
    @Autowired
    PasswordEncoder passwordEncoder;

    public void insert(Customer customer){
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        customerRepo.save(customer);
    }
    public void UpdateCustomer(int id, Customer customer){
        Customer customer1 = customerRepo.findById(id).get();
        customer1.setCustomer_name(customer.getCustomer_name());
        customer1.setCustomer_email(customer.getCustomer_email());
        customer1.setCustomer_phno(customer.getCustomer_phno());
        customerRepo.save(customer1);
    }
    public void UpdateMovie(int id){
        Movie movie = movieRepo.findById(id).get();
        Customer customer = userFromSecurity.userDetail();
        List<Movie> list = customer.getMovies();
        if(!list.contains(movie)){
            list.add(movie);
        }
    }
}
