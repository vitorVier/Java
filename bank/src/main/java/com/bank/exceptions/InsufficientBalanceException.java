package com.bank.exceptions;

import java.math.BigDecimal;

public class InsufficientBalanceException extends Exception {
    private BigDecimal balance;
    private BigDecimal amount;

    public InsufficientBalanceException(BigDecimal balance, BigDecimal amount) {
        super("Saldo insuficiente");
        this.balance = balance;
        this.amount = amount;
    }

    public String getDetails() {
        return String.format("Saldo disponível: R$ %.2f | Tentativa de saque: R$ %.2f", balance, amount);
    }
}
