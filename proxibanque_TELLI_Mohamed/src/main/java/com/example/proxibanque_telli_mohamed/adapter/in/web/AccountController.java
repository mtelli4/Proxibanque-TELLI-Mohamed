package com.example.proxibanque_telli_mohamed.adapter.in.web;

import com.example.proxibanque_telli_mohamed.adapter.in.web.dto.AccountDto;
import com.example.proxibanque_telli_mohamed.domain.model.Account;
import com.example.proxibanque_telli_mohamed.domain.port.in.AccountUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("accounts")
public class AccountController {
    private final AccountUseCase useCase;

    public AccountController(AccountUseCase useCase)
    {
        this.useCase = useCase;
    }

    private AccountDto toDto(Account account)
    {
        return new AccountDto(account.getId(), account.getBalance());
    }
    @GetMapping("{id}")
    public ResponseEntity<AccountDto> byId(@PathVariable Integer id)
    {
        return useCase.getAccountById(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
