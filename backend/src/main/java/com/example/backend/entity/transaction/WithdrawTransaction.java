package com.example.backend.entity.transaction;

import com.example.backend.entity.Customer;
import com.example.backend.entity.status.TransactionStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "withdraw_transaction")
public class WithdrawTransaction extends Transaction{

    public WithdrawTransaction(Customer sender, BigDecimal amount) {
        this.setSender(sender);
        this.setAmount(amount);
        initTransaction();
    }

    @Override
    public void execute() {
        Customer sender = getSender();
        if (hasInvalidSender() || isAmountInvalid()) {
            setStatus(TransactionStatus.FAILED);
            return;
        }

        if (sender.getBalance().compareTo(getAmount()) < 0) {
            setStatus(TransactionStatus.FAILED);
            return;
        }

        applyBalanceChange(sender, getAmount().negate());
    }
}
