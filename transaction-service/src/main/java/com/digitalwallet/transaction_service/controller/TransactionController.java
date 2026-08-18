package com.digitalwallet.transaction_service.controller;

import com.digitalwallet.transaction_service.entity.Transaction;
import com.digitalwallet.transaction_service.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(
            @Valid @RequestBody Transaction transaction) {

        Transaction created = service.createTransaction(transaction);

        return ResponseEntity.ok(created);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(service.getAllTransactions());
    }
}