package com.example.proxibanque_telli_mohamed.application;

import com.example.proxibanque_telli_mohamed.domain.model.Account;
import com.example.proxibanque_telli_mohamed.domain.port.in.TransferUseCase;
import com.example.proxibanque_telli_mohamed.domain.port.out.AccountRepositoryPort;

/**
 * Cas d'usage "virement de compte à compte".
 * <p>
 * Volontairement sans annotation Spring : le bean est déclaré dans {@code config.BeanConfig},
 * ce qui garde la couche application indépendante du framework (comme dans coffee-hexa).
 */
public class TransferService implements TransferUseCase {

    private final AccountRepositoryPort accountRepository;

    public TransferService(AccountRepositoryPort accountRepository) {
        this.accountRepository = accountRepository;
    }

    /**
     * Transfère {@code amount} du compte source vers le compte destination.
     *
     * @throws IllegalArgumentException si un compte est introuvable, si source = destination,
     *                                  ou si le montant est nul ou négatif
     * @throws IllegalStateException    si le compte source dépasserait son découvert
     */
    @Override
    public void transfer(int idSource, int idDest, float amount) {
        if (idSource == idDest) {
            throw new IllegalArgumentException("Source and destination accounts must be different");
        }

        Account source = findOrFail(idSource);
        Account dest = findOrFail(idDest);

        // Le débit passe en premier : s'il est refusé, l'exception sort avant toute
        // modification du compte destination et avant toute sauvegarde -> rien n'est persisté.
        source.debit(amount);
        dest.credit(amount);

        accountRepository.save(source);
        accountRepository.save(dest);
    }

    private Account findOrFail(int id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Account " + id + " not found"));
    }
}
