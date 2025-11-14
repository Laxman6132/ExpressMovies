package com.example.MovieExpress.Services;

import com.example.MovieExpress.repositories.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
    @Autowired
    MovieRepo movieRepo;

}
