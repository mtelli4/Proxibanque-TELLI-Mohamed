package com.example.proxibanque_telli_mohamed.domain.port.out;

import com.example.proxibanque_telli_mohamed.domain.model.Account;

import java.util.Optional;

public interface AccountRepositoryPort {
    Optional<Account> findById(int id);
    Account save(Account account);
}
