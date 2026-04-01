package com.bank.models;

import java.math.BigDecimal;

public class CurrentAccount extends Account {
    private BigDecimal overdraftLimit;

    public CurrentAccount(String accountNumber, BigDecimal balance, User user, BigDecimal overdraftLimit) {
        super(accountNumber, balance, user);
        this.overdraftLimit = overdraftLimit;
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(BigDecimal overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
}
