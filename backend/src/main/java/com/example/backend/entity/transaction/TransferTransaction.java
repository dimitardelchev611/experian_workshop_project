package com.example.backend.entity.transaction;

import com.example.backend.entity.Customer;
import com.example.backend.entity.status.TransactionStatus;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "transfer_transaction")
@NoArgsConstructor
public class TransferTransaction extends Transaction{

    public TransferTransaction(Customer sender, Customer receiver, BigDecimal amount) {
        if (sender == null || receiver == null) {
            throw new IllegalArgumentException("Sender and receiver cannot be null");
        }
        this.setSender(sender);
        this.setReceiver(receiver);
        this.setAmount(amount);
        initTransaction();
    }

    @Override
    public void execute() {
        if (hasInvalidSender() || hasInvalidReceiver() || isAmountInvalid()) {
            setStatus(TransactionStatus.FAILED);
            return;
        }

        Customer sender = getSender();
        Customer receiver = getReceiver();
        BigDecimal amount = getAmount();

        if (sender.getBalance().compareTo(amount) < 0) {
            setStatus(TransactionStatus.FAILED);
            return;
        }

        try {
            sender.setBalance(sender.getBalance().subtract(amount));
            receiver.setBalance(receiver.getBalance().add(amount));
            setStatus(TransactionStatus.COMPLETED);
        } catch (Exception e) {
            setStatus(TransactionStatus.FAILED);
        }
    }
}
