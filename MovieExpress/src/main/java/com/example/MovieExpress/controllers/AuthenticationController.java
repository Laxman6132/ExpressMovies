package com.example.MovieExpress.controllers;

import com.example.MovieExpress.Services.CustomerService;
import com.example.MovieExpress.models.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class AuthenticationController {
    @Autowired
    CustomerService customerService;
    @GetMapping("")
    public String loginpage(){
        return "login";
    }
    @GetMapping("/register")
    public String accountCreation(Model model){
        model.addAttribute("customer",new Customer());
        return "accountCreation";
    }
    @PostMapping("/createAccount")
    public String userinsert(@ModelAttribute("customer") Customer customer){
        customerService.insert(customer);
        return "redirect:/login";
    }
}
