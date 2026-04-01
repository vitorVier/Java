package com.bank.models;

public abstract class User {
    private String name;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String address;

    public User(String name, String lastName, String email, String password, String phone, String address) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
    }

    public void authUser(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) {
            System.out.println("User authenticated");
        } else {
            System.out.println("Invalid credentials");
        }
    }

    public void showInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Last Name: " + this.lastName);
        System.out.println("Email: " + this.email);
        System.out.println("Phone: " + this.phone);
        System.out.println("Address: " + this.address);
    }

    public abstract String getDocument();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
