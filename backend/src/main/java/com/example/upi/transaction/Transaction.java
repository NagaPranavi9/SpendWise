package com.example.upi.transaction;

import com.example.upi.account.Account;
import com.example.upi.user.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transactions", uniqueConstraints = @UniqueConstraint(
        name = "uk_transaction_source_external_account",
        columnNames = {"source", "external_id", "account_id"}))
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(name = "external_id", length = 160)
    private String externalId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TransactionSource source;

    @Column(nullable = false, length = 180)
    private String merchant;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(name = "amount_paise", nullable = false)
    private long amountPaise;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TransactionDirection direction;

    @Column(name = "reference_number", length = 100)
    private String referenceNumber;

    @Column(name = "notes", length = 500)
    private String notes;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Transaction() { }

    public Transaction(User user, Account account, String externalId,
                       TransactionSource source, String merchant, String category,
                       long amountPaise, TransactionDirection direction,
                       String referenceNumber, String notes, Instant occurredAt) {
        this.user = user;
        this.account = account;
        this.externalId = externalId;
        this.source = source;
        this.merchant = merchant;
        this.category = category;
        this.amountPaise = amountPaise;
        this.direction = direction;
        this.referenceNumber = referenceNumber;
        this.notes = notes;
        this.occurredAt = occurredAt;
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public Account getAccount() { return account; }
    public String getExternalId() { return externalId; }
    public TransactionSource getSource() { return source; }
    public String getMerchant() { return merchant; }
    public String getCategory() { return category; }
    public long getAmountPaise() { return amountPaise; }
    public TransactionDirection getDirection() { return direction; }
    public String getReferenceNumber() { return referenceNumber; }
    public String getNotes() { return notes; }
    public Instant getOccurredAt() { return occurredAt; }
    public Instant getCreatedAt() { return createdAt; }

    public void update(String merchant, String category, String notes) {
        this.merchant = merchant;
        this.category = category;
        this.notes = notes;
    }
}
