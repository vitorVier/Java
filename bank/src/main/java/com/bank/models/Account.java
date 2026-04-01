package com.bank.models;

import java.math.BigDecimal;

import com.bank.exceptions.InsufficientBalanceException;
import com.bank.interfaces.AccountMovement;

public abstract class Account implements AccountMovement {
    private String accountNumber;
    private BigDecimal balance;
    private User user;

    public Account(String accountNumber, BigDecimal balance, User user) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.user = user;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        this.balance = this.balance.add(amount);
        System.out.println("Deposit successful. New balance: " + this.balance);
    }

    public void withdraw(BigDecimal amount) throws InsufficientBalanceException {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }
        if (amount.compareTo(this.balance) > 0) {
            throw new InsufficientBalanceException(this.balance, amount);
        }
        this.balance = this.balance.subtract(amount);
        System.out.println("Withdrawal successful. New balance: " + this.balance);
    }

    public void transfer(Account originAccount, Account destinationAccount, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Invalid transfer amount");
            return;
        }
        if (amount.compareTo(originAccount.balance) > 0) {
            System.out.println("Insufficient balance");
            return;
        }
        if (originAccount == null || destinationAccount == null) {
            System.out.println("Invalid account");
            return;
        }
        originAccount.balance = originAccount.balance.subtract(amount);
        destinationAccount.balance = destinationAccount.balance.add(amount);
        System.out.println("Transfer successful. New balance: " + originAccount.balance);
        System.out.println("Transfer successful. New balance: " + destinationAccount.balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
