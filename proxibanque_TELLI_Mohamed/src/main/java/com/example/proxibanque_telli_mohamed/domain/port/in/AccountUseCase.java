package com.example.proxibanque_telli_mohamed.domain.port.in;

import com.example.proxibanque_telli_mohamed.domain.model.Account;

import java.util.Optional;

public interface AccountUseCase {
    Optional<Account> getAccountById(Integer id);
}
