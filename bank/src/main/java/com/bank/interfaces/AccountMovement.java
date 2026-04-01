package com.bank.interfaces;

import java.math.BigDecimal;

import com.bank.exceptions.InsufficientBalanceException;
import com.bank.models.Account;

public interface AccountMovement {
    public void deposit(BigDecimal amount);

    public void withdraw(BigDecimal amount) throws InsufficientBalanceException;

    public void transfer(Account originAccount, Account destinationAccount, BigDecimal amount)
            throws InsufficientBalanceException;
}
