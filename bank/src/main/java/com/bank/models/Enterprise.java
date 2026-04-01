package com.bank.models;

public class Enterprise extends User {
    private String cnpj;

    public Enterprise(String name, String lastName, String email, String password, String phone, String address,
            String cnpj) {
        super(name, lastName, email, password, phone, address);
        this.cnpj = cnpj;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("CNPJ: " + this.cnpj);
    }

    @Override
    public String getDocument() {
        return this.cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
