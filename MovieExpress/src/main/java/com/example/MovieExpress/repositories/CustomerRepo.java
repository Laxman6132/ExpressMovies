package com.example.MovieExpress.repositories;

import com.example.MovieExpress.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {
    @Query("SELECT u FROM Customer u WHERE LOWER(u.Username) = LOWER(:Username)")
    Optional<Customer> findByUsername(@Param("Username") String username);
}
