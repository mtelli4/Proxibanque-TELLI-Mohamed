package com.example.proxibanque_telli_mohamed.domain.model;

/**
 * Client de la banque. Les opérations sur le solde sont portées par {@link Account},
 * qui est seul responsable de ses règles (découvert, montants valides).
 */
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

    public Account getAccount() {
        return account;
    }
}
