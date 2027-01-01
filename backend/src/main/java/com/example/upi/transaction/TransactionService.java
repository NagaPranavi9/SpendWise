package com.example.upi.transaction;

import com.example.upi.account.Account;
import com.example.upi.account.AccountRepository;
import com.example.upi.account.AccountStatus;
import com.example.upi.common.DuplicateResourceException;
import com.example.upi.common.ResourceNotFoundException;
import com.example.upi.user.User;
import com.example.upi.user.UserRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              UserRepository userRepository,
                              AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public List<TransactionResponse> getTransactions(UUID userId, UUID accountId,
            String category, String search, Instant from, Instant to) {
        Specification<Transaction> spec = (root, query, cb) ->
                cb.equal(root.get("user").get("id"), userId);
        if (accountId != null) spec = spec.and((root, query, cb) ->
                cb.equal(root.get("account").get("id"), accountId));
        if (category != null && !category.isBlank()) spec = spec.and((root, query, cb) ->
                cb.equal(cb.lower(root.get("category")), category.toLowerCase()));
        if (search != null && !search.isBlank()) spec = spec.and((root, query, cb) -> {
            String pattern = "%" + search.toLowerCase() + "%";
            return cb.or(cb.like(cb.lower(root.get("merchant")), pattern),
                    cb.like(cb.lower(root.get("notes")), pattern),
                    cb.like(cb.lower(root.get("referenceNumber")), pattern));
        });
        if (from != null) spec = spec.and((root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("occurredAt"), from));
        if (to != null) spec = spec.and((root, query, cb) ->
                cb.lessThan(root.get("occurredAt"), to));
        return transactionRepository.findAll(spec, Sort.by(Sort.Direction.DESC, "occurredAt"))
                .stream().map(TransactionResponse::from).toList();
    }

    public TransactionResponse getTransaction(UUID userId, UUID transactionId) {
        return TransactionResponse.from(findOwnedTransaction(userId, transactionId));
    }

    @Transactional
    public TransactionResponse createTransaction(UUID userId, CreateTransactionRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Account account = accountRepository.findById(request.accountId())
                .filter(a -> a.getUser().getId().equals(userId))
                .orElseThrow(() -> new ResourceNotFoundException("Connected account not found"));
        if (account.getStatus() != AccountStatus.CONNECTED) {
            throw new IllegalStateException("Transactions can only be added to connected accounts");
        }
        if (request.externalId() != null && !request.externalId().isBlank()
                && transactionRepository.existsBySourceAndExternalIdAndAccountId(
                        request.source(), request.externalId(), account.getId())) {
            throw new DuplicateResourceException("This transaction already exists");
        }
        Transaction transaction = new Transaction(user, account, request.externalId(),
                request.source(), request.merchant().trim(), request.category().trim(),
                request.amountPaise(), request.direction(), request.referenceNumber(),
                request.notes(), request.occurredAt());
        return TransactionResponse.from(transactionRepository.save(transaction));
    }

    @Transactional
    public TransactionResponse updateTransaction(UUID userId, UUID transactionId,
                                                   UpdateTransactionRequest request) {
        Transaction transaction = findOwnedTransaction(userId, transactionId);
        transaction.update(request.merchant().trim(), request.category().trim(), request.notes());
        return TransactionResponse.from(transaction);
    }

    @Transactional
    public void deleteTransaction(UUID userId, UUID transactionId) {
        transactionRepository.delete(findOwnedTransaction(userId, transactionId));
    }

    private Transaction findOwnedTransaction(UUID userId, UUID transactionId) {
        return transactionRepository.findByIdAndUserId(transactionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
    }
}
