package com.example.MovieExpress.Config;

import com.example.MovieExpress.Services.CustomerUserDetailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception{
        http.authenticationProvider(daoAuthenticationProvider());
        http.csrf(csrf-> csrf.disable());
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers( "/login/**", "/css/**", "/js/**", "/Images/**").permitAll()
                .requestMatchers("/home/**").authenticated()
                .anyRequest().permitAll()
        ).formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/home")
                .permitAll()).logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                );
        return http.build();
    }
    @Bean
    public UserDetailsService userDetailsService(){
        return new CustomerUserDetailService();

    }
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider Dao = new DaoAuthenticationProvider();
        Dao.setUserDetailsService(userDetailsService());
        Dao.setPasswordEncoder(passwordEncoder());
        return Dao;
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
