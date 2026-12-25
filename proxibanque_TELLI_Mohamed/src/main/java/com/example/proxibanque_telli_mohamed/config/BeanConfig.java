package com.example.proxibanque_telli_mohamed.config;

import com.example.proxibanque_telli_mohamed.application.AccountService;
import com.example.proxibanque_telli_mohamed.application.TransferService;
import com.example.proxibanque_telli_mohamed.domain.model.Account;
import com.example.proxibanque_telli_mohamed.domain.port.in.AccountUseCase;
import com.example.proxibanque_telli_mohamed.domain.port.in.TransferUseCase;
import com.example.proxibanque_telli_mohamed.domain.port.out.AccountRepositoryPort;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

/**
 * Assemblage de l'hexagone : seul endroit où Spring "connaît" les services applicatifs.
 * On expose le port d'entrée (interface), pas la classe concrète.
 */
@Configuration
public class BeanConfig {

    @Bean
    TransferUseCase transferUseCase(AccountRepositoryPort accountRepository) {
        return new TransferService(accountRepository);
    }

    @Bean
    AccountUseCase accountUseCase(AccountRepositoryPort accountRepository) {
        return new AccountService(accountRepository);
    }

    @Bean
    CommandLineRunner commandLineRunner(AccountRepositoryPort accountRepository) {
        return args -> {
            accountRepository.save(new Account(1, 500, new Date()));
            accountRepository.save(new Account(2, 0, new Date()));
        };
    }
}
