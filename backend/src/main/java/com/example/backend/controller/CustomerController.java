package com.example.backend.controller;

import com.example.backend.dto.PasswordChangeRequest;
import com.example.backend.entity.Customer;
import com.example.backend.entity.Transaction;
import com.example.backend.repository.CustomerRepository;
import com.example.backend.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepo;
    private final TransactionRepository transactionRepo;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CustomerController(CustomerRepository customerRepo,
                              TransactionRepository transactionRepo) {
        this.customerRepo = customerRepo;
        this.transactionRepo = transactionRepo;
    }


    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id,
                                            @AuthenticationPrincipal UserDetails userDetails) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Ensure that the authenticated user is the owner of the customer
        if (!customer.getEmail().equals(userDetails.getUsername())) {
            return ResponseEntity.status(403).build(); // Forbidden
        }

        return ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateProfile(@PathVariable Long id,
                                                  @AuthenticationPrincipal UserDetails userDetails,
                                                  @RequestBody Customer updated) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getEmail().equals(userDetails.getUsername())) {
            return ResponseEntity.status(403).build(); // Forbidden
        }

        if (updated.getFullName() != null) customer.setFullName(updated.getFullName());
        customerRepo.save(customer);

        return ResponseEntity.ok(customer);
    }


    @PutMapping("/{id}/password")
    public ResponseEntity<String> changePassword(@PathVariable Long id,
                                                 @AuthenticationPrincipal UserDetails userDetails,
                                                 @RequestBody PasswordChangeRequest request) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getEmail().equals(userDetails.getUsername())) {
            return ResponseEntity.status(403).build(); // Forbidden
        }

        // Check if the current password is correct
        if (!passwordEncoder.matches(request.getOldPassword(), customer.getPassword())) {
            return ResponseEntity.badRequest().body("Current password is incorrect");
        }

        // Password change
        customer.setPassword(passwordEncoder.encode(request.getNewPassword()));
        customerRepo.save(customer);

        return ResponseEntity.ok("Password changed successfully");
    }

    // Balance check
    @GetMapping("/{id}/balance")
    public ResponseEntity<BigDecimal> getBalance(@PathVariable Long id,
                                                 @AuthenticationPrincipal UserDetails userDetails) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getEmail().equals(userDetails.getUsername())) {
            return ResponseEntity.status(403).build();
        }

        return ResponseEntity.ok(customer.getBalance());
    }

    // Transaction history
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable Long id,
                                                             @AuthenticationPrincipal UserDetails userDetails) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getEmail().equals(userDetails.getUsername())) {
            return ResponseEntity.status(403).build();
        }

        List<Transaction> transactions = transactionRepo.findByCustomerOrderByCreatedAtDesc(customer);
        return ResponseEntity.ok(transactions);
    }
}

