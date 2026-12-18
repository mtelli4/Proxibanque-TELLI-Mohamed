package com.example.proxibanque_telli_mohamed.domain.model;

public class Customer {
    private String lastname;
    private String firstname;
    private String address;
    private int postalCode;
    private String city;
    private Account account;

    public Customer(String lastname, String firstname, String address, int postalCode, String city, Account account) {
        this.lastname = lastname;
        this.firstname = firstname;
        this.address = address;
        this.postalCode = postalCode;
        this.city = city;
        this.account = account;
    }

    public void creditAccount(float amount) {
        float balance = this.account.getBalance();
        this.account.setBalance(balance + amount);
    }

    public void debitAccount(float amount) {
        float balance = this.account.getBalance();
        if (balance - amount >= -this.account.getOverdraftLimit())
            this.account.setBalance(balance - amount);
        else
            throw new IllegalStateException("Account overdraft limit reached. Try with a smaller amount or credit your account before.");
    }
}
