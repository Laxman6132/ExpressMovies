package com.example.MovieExpress.controllers;

import com.example.MovieExpress.Services.CustomerService;
import com.example.MovieExpress.models.Movie;
import com.example.MovieExpress.repositories.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/home")
public class MovieController {
    @Autowired
    MovieRepo movieRepo;
    @Autowired
    CustomerService customerService;
    @GetMapping("")
   public String home_page(Model model){
        List<Movie> movies = movieRepo.findAll();
        model.addAttribute("movies",movies);
        return "Home";
    }
    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable int id,Model model){
        Movie movie = movieRepo.findById(id).get();
        model.addAttribute("movie",movie);
        return "payment-details";
    }
    @PostMapping("/buySuccess/{id}")
    public String buysuccess(@PathVariable int id,Model model){
        Movie movie = movieRepo.findById(id).get();
        customerService.UpdateMovie(id);
        model.addAttribute("movie",movie);
        return "Buy-succesful";
    }

}