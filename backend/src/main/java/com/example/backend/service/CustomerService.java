package com.example.backend.service;

import com.example.backend.entity.Customer;
import com.example.backend.entity.transaction.Transaction;
import com.example.backend.repository.CustomerRepository;
import com.example.backend.repository.TransactionRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepo;
    private final TransactionRepository transactionRepo;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CustomerService(CustomerRepository customerRepo,
                           TransactionRepository transactionRepo) {
        this.customerRepo = customerRepo;
        this.transactionRepo = transactionRepo;
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }


    public void changePassword(Long id, String email, String oldPassword, String newPassword) {
        Customer customer = getCustomerById(id);

        if (!passwordEncoder.matches(oldPassword, customer.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        customer.setPassword(passwordEncoder.encode(newPassword));
        customerRepo.save(customer);
    }

    public BigDecimal getBalance(Long id, String email) {
        return getCustomerById(id).getBalance();
    }


    public List<Transaction> getTransactions(Long id, String email) {
        Customer customer = getCustomerById(id);
        return transactionRepo.findByCustomerOrderByCreatedAtDesc(customer);
    }



}
