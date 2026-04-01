package com.bank.service;

import java.util.ArrayList;
import java.util.List;

import com.bank.models.Account;
import com.bank.models.User;

public class AccountManager {
    List<Account> accounts = new ArrayList<>();
    List<User> users = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void printAccounts() {
        System.out.println("\nListando Contas:");
        for (Account account : accounts) {
            System.out.println(account.getAccountNumber() + " - " + account.getUser().getName() + " - "
                    + account.getUser().getDocument());
        }
    }

    public void printUsers() {
        System.out.println("\nListando Usuários:");
        for (User user : users) {
            System.out.println(user.getName() + " " + user.getLastName() + " - " + user.getDocument());
        }
    }

    // Filtrar usuário pelo nome
    public User findUserByName(String name) {
        return users.stream().filter(user -> user.getName().equals(name)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));
    }

    // Filtrar usuário pelo cpf se for Person | Filtra usuário pelo cnpj se for
    // Enterprise
    public User findUserByDocument(String document) {
        return users.stream().filter(user -> user.getDocument().equals(document)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));
    }

    // Filtro de Conta
    public Account findAccountByNumber(String accountNumber) {
        return accounts.stream().filter(account -> account.getAccountNumber().equals(accountNumber)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found!"));
    }
}
