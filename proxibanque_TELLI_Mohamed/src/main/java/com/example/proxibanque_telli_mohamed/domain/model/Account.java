package com.example.proxibanque_telli_mohamed.domain.model;

import java.util.Date;

public class Account {
    private int id;
    private float balance;
    private Date creationDate;
    private final int overdraftLimit = 1000;

    public Account(int id, float balance, Date creationDate) {
        this.id = id;
        this.balance = balance;
        this.creationDate = creationDate;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getOverdraftLimit() {
        return overdraftLimit;
    }
}
