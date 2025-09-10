package com.example.backend.controller;

import com.example.backend.entity.Customer;
import com.example.backend.entity.Loan;
import com.example.backend.entity.status.LoanStatus;
import com.example.backend.entity.transaction.Transaction;
import com.example.backend.repository.CustomerRepository;
import com.example.backend.repository.LoanRepository;
import com.example.backend.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')") // само потребители с ROLE_ADMIN имат достъп
public class AdminController {

    private final CustomerRepository customerRepo;
    private final TransactionRepository transactionRepo;
    private final LoanRepository loanRepo;

    public AdminController(CustomerRepository customerRepo,
                           TransactionRepository transactionRepo,
                           LoanRepository loanRepo) {
        this.customerRepo = customerRepo;
        this.transactionRepo = transactionRepo;
        this.loanRepo = loanRepo;
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerRepo.findAll());
    }

    // Get specified customer transactions
    @GetMapping("/customers/{id}/transactions")
    public ResponseEntity<List<Transaction>> getCustomerTransactions(@PathVariable Long id) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        List<Transaction> transactions = transactionRepo.findByCustomerOrderByCreatedAtDesc(customer);
        return ResponseEntity.ok(transactions);
    }

    // Get all loan requests
    @GetMapping("/loans")
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(loanRepo.findAll());
    }

    // Loan approval
    @PostMapping("/loans/{loanId}/approve")
    public ResponseEntity<String> approveLoan(@PathVariable Long loanId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setStatus(LoanStatus.APPROVED);
        loanRepo.save(loan);
        return ResponseEntity.ok("Loan approved");
    }

    // Loan rejection
    @PostMapping("/loans/{loanId}/reject")
    public ResponseEntity<String> rejectLoan(@PathVariable Long loanId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setStatus(LoanStatus.REJECTED);
        loanRepo.save(loan);
        return ResponseEntity.ok("Loan rejected");
    }
}