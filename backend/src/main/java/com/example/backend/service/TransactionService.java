package com.example.backend.service;

import com.example.backend.entity.Customer;
import com.example.backend.entity.transaction.DepositTransaction;
import com.example.backend.entity.transaction.Transaction;
import com.example.backend.entity.transaction.TransferTransaction;
import com.example.backend.entity.transaction.WithdrawTransaction;
import com.example.backend.repository.CustomerRepository;
import com.example.backend.entity.status.TransactionStatus;
import com.example.backend.repository.TransactionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {

    private final CustomerRepository customerRepo;
    private final TransactionRepository transactionRepo;

    public TransactionService(CustomerRepository customerRepo, TransactionRepository transactionRepo) {
        this.customerRepo = customerRepo;
        this.transactionRepo = transactionRepo;
    }

    @Transactional
    public Transaction deposit(Customer receiver, BigDecimal amount) {
        DepositTransaction tx = new DepositTransaction(receiver, amount);
        tx.execute();
        customerRepo.save(receiver);
        return transactionRepo.save(tx);
    }

    @Transactional
    public Transaction withdraw(Customer sender, BigDecimal amount) {
        WithdrawTransaction tx = new WithdrawTransaction(sender, amount);
        tx.execute();
        customerRepo.save(sender);
        return transactionRepo.save(tx);
    }

    @Transactional
    public Transaction transfer(Customer sender, Customer receiver, BigDecimal amount) {
        TransferTransaction tx = new TransferTransaction(sender, receiver, amount);
        tx.execute();

        customerRepo.save(sender);
        customerRepo.save(receiver);
        return transactionRepo.save(tx);
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

}