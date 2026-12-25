package com.example.proxibanque_telli_mohamed.adapter.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public record TransferDto(
        @Positive(message = "Id must be strictly positive") int srcId,
        @Positive(message = "Id must be strictly positive") int destId,
        @Positive(message = "Amount must be strictly positive") float amount) {
}
