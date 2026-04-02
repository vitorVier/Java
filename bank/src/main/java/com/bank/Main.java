package com.bank;

import java.math.BigDecimal;

import com.bank.exceptions.InsufficientBalanceException;
import com.bank.models.CurrentAccount;
import com.bank.models.Enterprise;
import com.bank.models.Person;
import com.bank.models.User;
import com.bank.service.AccountManager;
import com.bank.service.TransactionService;

public class Main {
        public static void main(String[] args) {
                User user = new Person("John", "Doe", "teste@example.com", "password123", "123456789",
                                "123 Main St, Anytown, USA", "123.456.789-00");
                User user2 = new Enterprise("Unifique", "", "teste@example.com", "password123", "123456789",
                                "123 Main St, Anytown, USA", "12.345.678/0001-90");

                CurrentAccount personCurrentAccount = new CurrentAccount("123456789", BigDecimal.valueOf(0), user,
                                BigDecimal.valueOf(500));
                CurrentAccount enterpriseCurrentAccount = new CurrentAccount("123456789", BigDecimal.valueOf(0), user2,
                                BigDecimal.valueOf(500));

                TransactionService transactionService = new TransactionService();

                transactionService.deposit(personCurrentAccount, BigDecimal.valueOf(500));

                transactionService.deposit(enterpriseCurrentAccount, BigDecimal.valueOf(200));

                personCurrentAccount.transfer(enterpriseCurrentAccount, personCurrentAccount, BigDecimal.valueOf(100));

                AccountManager accountManager = new AccountManager();
                accountManager.addUser(user);
                accountManager.addUser(user2);
                accountManager.addAccount(personCurrentAccount);
                accountManager.addAccount(enterpriseCurrentAccount);

                accountManager.printAccounts();

                System.out.println("\nTeste Filtros:");
                System.out.println(accountManager.findUserByName("John").getName() + " - "
                                + accountManager.findUserByName("John").getDocument());
                System.out.println(accountManager.findUserByDocument("123.456.789-00").getName() + " - "
                                + accountManager.findUserByDocument("123.456.789-00").getDocument());
                System.out.println(accountManager.findAccountByNumber("123456789").getAccountNumber() + " - "
                                + accountManager.findAccountByNumber("123456789").getUser().getName());

                System.out.println("\nTestando Exceções:");
                try {
                        personCurrentAccount.withdraw(BigDecimal.valueOf(5000));
                } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                        System.out.println(e.getDetails());
                }
        }
}