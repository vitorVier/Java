package com.bank.models;

public class Person extends User {
    private String cpf;

    public Person(String name, String lastName, String email, String password, String phone, String address,
            String cpf) {
        super(name, lastName, email, password, phone, address);
        this.cpf = cpf;
    }

    @Override
    public String getDocument() {
        return this.cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("CPF: " + this.cpf);
    }
}
