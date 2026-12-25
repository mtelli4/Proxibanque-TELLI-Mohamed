package com.example.proxibanque_telli_mohamed.application;

import com.example.proxibanque_telli_mohamed.domain.model.Account;
import com.example.proxibanque_telli_mohamed.domain.port.in.AccountUseCase;
import com.example.proxibanque_telli_mohamed.domain.port.out.AccountRepositoryPort;

import java.util.Optional;

public class AccountService implements AccountUseCase {
    private final AccountRepositoryPort accountRepository;
    public AccountService(AccountRepositoryPort accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Optional<Account> getAccountById(Integer id)
    {
        return accountRepository.findById(id);
    }
}
