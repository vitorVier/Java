package com.bank.service;

import java.math.BigDecimal;

import com.bank.exceptions.InsufficientBalanceException;
import com.bank.models.Account;
import com.bank.models.CurrentAccount;

public class TransactionService {
    public void deposit(CurrentAccount account, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser positivo.");
        }

        try {
            account.deposit(amount);
            System.out.println("Depósito de R$ " + amount + " realizado com sucesso!");
        } catch (Exception e) {
            throw new IllegalStateException("Falha no depósito: " + e.getMessage());
        }

    }

    public void withdraw(CurrentAccount account, BigDecimal amount) throws InsufficientBalanceException {
        // 1. Validação de argumento (Unchecked Exception nativa do Java)
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser positivo.");
        }

        // 2. Validação de regra de negócio (Nossa Checked Exception)
        if (amount.compareTo(account.getBalance()) > 0) {
            throw new InsufficientBalanceException(account.getBalance(), amount);
        }

        account.setBalance(account.getBalance().subtract(amount));
        System.out.println("Saque de R$ " + amount + " realizado com sucesso!");
    }

    public void transfer(Account origin, Account destination, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor da transferência deve ser positivo.");
        }
        try {
            origin.withdraw(amount);
            destination.deposit(amount);
            System.out.println("Transferência de R$ " + amount + " concluída.");
        } catch (InsufficientBalanceException e) {
            throw new IllegalStateException("Falha na transferência: " + e.getMessage());
        }
    }
}