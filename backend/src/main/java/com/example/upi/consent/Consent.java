package com.example.upi.consent;

import com.example.upi.account.Account;
import com.example.upi.user.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "account_consents")
public class Consent {
    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(name = "purpose", nullable = false, length = 300)
    private String purpose;

    @Column(name = "valid_until", nullable = false)
    private Instant validUntil;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ConsentStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

    protected Consent() { }

    public Consent(User user, Account account, String purpose, Instant validUntil) {
        this.user = user;
        this.account = account;
        this.purpose = purpose;
        this.validUntil = validUntil;
        this.status = ConsentStatus.ACTIVE;
    }

    @PrePersist
    void onCreate() {
        if (id == null) id = UUID.randomUUID();
        if (createdAt == null) createdAt = Instant.now();
    }

    public void revoke() {
        if (status == ConsentStatus.ACTIVE) {
            status = ConsentStatus.REVOKED;
            revokedAt = Instant.now();
        }
    }

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public Account getAccount() { return account; }
    public String getPurpose() { return purpose; }
    public Instant getValidUntil() { return validUntil; }
    public ConsentStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getRevokedAt() { return revokedAt; }
}
