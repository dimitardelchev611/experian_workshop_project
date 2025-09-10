package com.example.backend.controller;

import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.PasswordChangeRequest;
import com.example.backend.dto.RegistrationRequest;
import com.example.backend.entity.Customer;
import com.example.backend.jwt.JwtService;

import com.example.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public AuthController(AuthService authService,
                          JwtService jwtService,
                          UserDetailsService userDetailsService) {
        this.authService = authService;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginRequest request) {
        Customer customer = authService.login(request);

        UserDetails userDetails = userDetailsService.loadUserByUsername(customer.getEmail());

        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegistrationRequest request) {
        authService.register(request);
        return ResponseEntity.ok("User registered successfully");
    }

    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestParam Long customerId,
            @RequestBody @Valid PasswordChangeRequest request
    ) {
        authService.changePassword(customerId, request.getNewPassword());
        return ResponseEntity.ok("Password updated successfully");
    }
}
