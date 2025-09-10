package com.example.backend.entity.transaction;

import com.example.backend.entity.Customer;
import com.example.backend.entity.status.TransactionStatus;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "deposit_transaction")
@NoArgsConstructor
public class DepositTransaction extends Transaction {

    public DepositTransaction(Customer receiver, BigDecimal amount) {
        this.setReceiver(receiver);
        this.setAmount(amount);
        initTransaction();
    }

    @Override
    public void execute() {
        if (hasInvalidReceiver() || isAmountInvalid()) {
            setStatus(TransactionStatus.FAILED);
            return;
        }
        applyBalanceChange(getReceiver(), getAmount());
    }
}
