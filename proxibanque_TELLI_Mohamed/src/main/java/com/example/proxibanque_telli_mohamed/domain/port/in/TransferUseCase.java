package com.example.proxibanque_telli_mohamed.domain.port.in;

public interface TransferUseCase {
    void transfer(int idSource, int idDest, float amount);
}
