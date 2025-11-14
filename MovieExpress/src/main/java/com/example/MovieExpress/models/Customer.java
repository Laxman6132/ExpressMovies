package com.example.MovieExpress.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customer_id;
    private String customer_name,customer_email,customer_phno,Username,password,role;
    @ManyToMany
    @JoinTable(
            name = "Customer_bookings",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_id")
    )
    private List<Movie> Movies = new ArrayList<>();

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getCustomer_email() {
        return customer_email;
    }

    public void setCustomer_email(String customer_email) {
        this.customer_email = customer_email;
    }

    public String getCustomer_phno() {
        return customer_phno;
    }

    public void setCustomer_phno(String customer_phno) {
        this.customer_phno = customer_phno;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Movie> getMovies() {
        return Movies;
    }

    public void setMovies(List<Movie> movies) {
        Movies = movies;
    }

    public Customer(int customer_id, String customer_name, String customer_email, String customer_phno, String username, String password, String role, List<Movie> Movies) {
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.customer_email = customer_email;
        this.customer_phno = customer_phno;
        Username = username;
        this.password = password;
        this.role = role;
        this.Movies = Movies;
    }

    public Customer() {
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customer_id=" + customer_id +
                ", customer_name='" + customer_name + '\'' +
                ", customer_email='" + customer_email + '\'' +
                ", customer_phno='" + customer_phno + '\'' +
                ", Username='" + Username + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", courses=" + Movies +
                '}';
    }
}
