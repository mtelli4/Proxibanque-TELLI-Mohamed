package com.example.proxibanque_telli_mohamed.domain.model;

import java.util.Date;

/**
 * Compte courant d'un client.
 * <p>
 * Le solde n'est modifiable qu'à travers {@link #credit(float)} et {@link #debit(float)} :
 * c'est ce qui garantit que la règle du découvert ne peut jamais être contournée.
 */
public class Account {

    /** Autorisation de découvert par défaut imposée par le sujet (1000 €). */
    private static final int DEFAULT_OVERDRAFT_LIMIT = 1000;

    private final int id;
    private float balance;
    private final Date creationDate;
    private final int overdraftLimit = DEFAULT_OVERDRAFT_LIMIT;

    public Account(int id, float balance, Date creationDate) {
        this.id = id;
        this.balance = balance;
        this.creationDate = creationDate;
    }

    /**
     * Crédite le compte.
     *
     * @param amount montant strictement positif
     * @throws IllegalArgumentException si le montant est nul ou négatif
     */
    public void credit(float amount) {
        requirePositive(amount);
        this.balance += amount;
    }

    /**
     * Débite le compte, dans la limite du découvert autorisé (borne de -1000 € incluse).
     * En cas de refus, le solde reste inchangé.
     *
     * @param amount montant strictement positif
     * @throws IllegalArgumentException si le montant est nul ou négatif
     * @throws IllegalStateException    si le débit ferait passer le solde sous -découvert
     */
    public void debit(float amount) {
        requirePositive(amount);
        if (balance - amount < -overdraftLimit) {
            throw new IllegalStateException(
                    "Account overdraft limit reached. Try with a smaller amount or credit your account before.");
        }
        this.balance -= amount;
    }

    /** Garde commune au crédit et au débit (évite de dupliquer le contrôle). */
    private static void requirePositive(float amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount is negative or null. Try with a positive value");
        }
    }

    public int getId() {
        return id;
    }

    public float getBalance() {
        return balance;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public int getOverdraftLimit() {
        return overdraftLimit;
    }
}
