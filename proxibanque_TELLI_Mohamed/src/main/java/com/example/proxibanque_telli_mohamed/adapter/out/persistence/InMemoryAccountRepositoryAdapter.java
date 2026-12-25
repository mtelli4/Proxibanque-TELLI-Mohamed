package com.example.proxibanque_telli_mohamed.adapter.out.persistence;

import com.example.proxibanque_telli_mohamed.domain.model.Account;
import com.example.proxibanque_telli_mohamed.domain.port.out.AccountRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Adaptateur de persistance provisoire, en mémoire.
 * <p>
 * Il implémente le port de sortie : le jour où on passera à JPA, on écrira un autre
 * adaptateur et ni le domaine ni le service n'auront à changer.
 * Les données sont perdues à chaque redémarrage.
 */
@Component
public class InMemoryAccountRepositoryAdapter implements AccountRepositoryPort {

    // ConcurrentHashMap : plusieurs requêtes HTTP peuvent accéder au stockage en parallèle.
    private final Map<Integer, Account> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<Account> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Account save(Account account) {
        storage.put(account.getId(), account);
        return account;
    }
}
