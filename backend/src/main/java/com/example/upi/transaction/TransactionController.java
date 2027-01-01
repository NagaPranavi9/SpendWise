package com.example.upi.transaction;

import jakarta.validation.Valid;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<TransactionResponse> getTransactions(
            @RequestParam UUID userId,
            @RequestParam(required = false) UUID accountId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Instant from,
            @RequestParam(required = false) Instant to) {
        return transactionService.getTransactions(userId, accountId, category, search, from, to);
    }

    @GetMapping("/{transactionId}")
    public TransactionResponse getTransaction(@RequestParam UUID userId,
            @PathVariable UUID transactionId) {
        return transactionService.getTransaction(userId, transactionId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestParam UUID userId,
            @Valid @RequestBody CreateTransactionRequest request) {
        return transactionService.createTransaction(userId, request);
    }

    @PutMapping("/{transactionId}")
    public TransactionResponse updateTransaction(@RequestParam UUID userId,
            @PathVariable UUID transactionId,
            @Valid @RequestBody UpdateTransactionRequest request) {
        return transactionService.updateTransaction(userId, transactionId, request);
    }

    @DeleteMapping("/{transactionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTransaction(@RequestParam UUID userId,
            @PathVariable UUID transactionId) {
        transactionService.deleteTransaction(userId, transactionId);
    }
}
