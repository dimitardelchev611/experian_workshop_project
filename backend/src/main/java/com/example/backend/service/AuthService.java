package com.example.backend.service;

import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.RegistrationRequest;
import com.example.backend.entity.Customer;
import com.example.backend.repository.CustomerRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final CustomerRepository customerRepo;
    private final AuthenticationManager authenticationManager;

    public AuthService(PasswordEncoder passwordEncoder, CustomerRepository customerRepo, AuthenticationManager authenticationManager) {
        this.passwordEncoder = passwordEncoder;
        this.customerRepo = customerRepo;
        this.authenticationManager = authenticationManager;
    }

    public Customer login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
        );

        if (!authentication.isAuthenticated()) {
            throw new RuntimeException("Invalid email or password");
        }

        return customerRepo.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found after login"));
    }

    public void register(RegistrationRequest registrationRequest) {
        if (customerRepo.findByEmail(registrationRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Customer customer = new Customer();
        customer.setEmail(registrationRequest.getEmail());
        customer.setFullName(registrationRequest.getFullName());
        customer.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
        customer.setBalance(BigDecimal.ZERO);

        customerRepo.save(customer);
    }

    public Customer getById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public void changePassword(Long customerId, String newPassword) {
        Customer customer = getById(customerId);
        customer.setPassword(passwordEncoder.encode(newPassword));
        customerRepo.save(customer);
    }
}
