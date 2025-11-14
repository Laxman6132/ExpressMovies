package com.example.MovieExpress.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int movie_id;
    private String movie_name;
    private String movie_description;
    private String movie_rating;
    private String movie_image;
    private String movie_price;
    @ManyToMany(mappedBy = "Movies")
    private List<Customer> users = new ArrayList<>();

    public String getMovie_price() {
        return movie_price;
    }

    public void setMovie_price(String movie_price) {
        this.movie_price = movie_price;
    }

    public String getMovie_image() {
        return movie_image;
    }

    public void setMovie_image(String movie_image) {
        this.movie_image = movie_image;
    }

    public int getMovie_id() {
        return movie_id;
    }

    public void setMovie_id(int movie_id) {
        this.movie_id = movie_id;
    }

    public String getMovie_name() {
        return movie_name;
    }

    public void setMovie_name(String movie_name) {
        this.movie_name = movie_name;
    }

    public String getMovie_description() {
        return movie_description;
    }

    public void setMovie_description(String movie_description) {
        this.movie_description = movie_description;
    }

    public String getMovie_rating() {
        return movie_rating;
    }

    public void setMovie_rating(String movie_rating) {
        this.movie_rating = movie_rating;
    }

    public List<Customer> getUsers() {
        return users;
    }

    public void setUsers(List<Customer> users) {
        this.users = users;
    }

    public Movie(int movie_id, String movie_name, String movie_description, String movie_rating, String movie_image, String movie_price, List<Customer> users) {
        this.movie_id = movie_id;
        this.movie_name = movie_name;
        this.movie_description = movie_description;
        this.movie_rating = movie_rating;
        this.movie_image = movie_image;
        this.movie_price = movie_price;
        this.users = users;
    }

    public Movie() {
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movie_id=" + movie_id +
                ", movie_name='" + movie_name + '\'' +
                ", movie_description='" + movie_description + '\'' +
                ", movie_rating='" + movie_rating + '\'' +
                ", movie_image='" + movie_image + '\'' +
                ", movie_price='" + movie_price + '\'' +
                ", users=" + users +
                '}';
    }
}
