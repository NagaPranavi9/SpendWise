package com.example.upi.merchant;

import com.example.upi.common.ResourceNotFoundException;
import com.example.upi.transaction.TransactionDirection;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public MerchantService(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;
    }

    public List<MerchantSummary> getTopMerchants(UUID userId, int limit) {
        if (userId == null) {
            throw new IllegalArgumentException("userId is required");
        }
        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException("limit must be between 1 and 100");
        }

        return merchantRepository.findMerchantSummaries(
                        userId, TransactionDirection.DEBIT, PageRequest.of(0, limit))
                .stream()
                .map(this::toSummary)
                .toList();
    }

    public MerchantSummary getMerchantSummary(UUID userId, String merchant) {
        if (userId == null) {
            throw new IllegalArgumentException("userId is required");
        }
        if (merchant == null || merchant.isBlank()) {
            throw new IllegalArgumentException("merchant is required");
        }

        return merchantRepository.findMerchantSummary(
                        userId, TransactionDirection.DEBIT, merchant.trim())
                .stream()
                .findFirst()
                .map(this::toSummary)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No spending transactions found for merchant: " + merchant));
    }

    private MerchantSummary toSummary(MerchantSummaryProjection projection) {
        return new MerchantSummary(
                projection.getMerchant(),
                projection.getTotalSpentPaise() == null ? 0L : projection.getTotalSpentPaise(),
                projection.getTransactionCount() == null ? 0L : projection.getTransactionCount(),
                projection.getLastTransactionAt()
        );
    }
}
