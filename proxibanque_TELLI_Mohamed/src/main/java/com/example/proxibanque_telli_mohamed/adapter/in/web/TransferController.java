package com.example.proxibanque_telli_mohamed.adapter.in.web;

import com.example.proxibanque_telli_mohamed.adapter.in.web.dto.TransferDto;
import com.example.proxibanque_telli_mohamed.domain.port.in.TransferUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("transfers")
public class TransferController {
    private final TransferUseCase useCase;

    public TransferController(TransferUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("")
    public ResponseEntity<Void> transfer(@RequestBody @Valid TransferDto body)
    {
        useCase.transfer(body.srcId(), body.destId(), body.amount());
        return ResponseEntity.ok().build();
    }
}
