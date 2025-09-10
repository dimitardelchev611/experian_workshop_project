package com.example.backend.entity.transaction;

import com.example.backend.entity.Customer;
import com.example.backend.entity.status.TransactionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private Customer sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private Customer receiver; // може да е null при депозит/withdraw

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();


    protected void initTransaction() {
        this.setStatus(TransactionStatus.PENDING);
        this.setCreatedAt(java.time.LocalDateTime.now());
    }

    public boolean isAmountInvalid() {
        return amount == null || amount.signum() <= 0;
    }

    protected boolean hasInvalidSender() {
        return sender == null;
    }

    protected boolean hasInvalidReceiver() {
        return receiver == null;
    }

    protected void applyBalanceChange(Customer customer, BigDecimal delta) {
        try {
            customer.setBalance(customer.getBalance().add(delta));
            setStatus(TransactionStatus.COMPLETED);
        } catch (Exception e) {
            setStatus(TransactionStatus.FAILED);
        }
    }

    public abstract void execute();
}