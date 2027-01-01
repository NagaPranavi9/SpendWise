package com.example.upi.account;

import com.example.upi.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "connected_accounts")
public class Account {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "provider_name", nullable = false, length = 100)
    private String providerName;

    @Column(name = "account_name", nullable = false, length = 120)
    private String accountName;

    @Column(name = "account_type", nullable = false, length = 40)
    private String accountType;

    @Column(name = "masked_account_number", nullable = false, length = 30)
    private String maskedAccountNumber;

    @Column(nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountStatus status;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    protected Account() {
    }

    public Account(User user, String providerName, String accountName,
                   String accountType, String maskedAccountNumber, String currency) {
        this.user = user;
        this.providerName = providerName;
        this.accountName = accountName;
        this.accountType = accountType;
        this.maskedAccountNumber = maskedAccountNumber;
        this.currency = currency;
        this.status = AccountStatus.CONNECTED;
    }

    @PrePersist
    void onCreate() {
        if (id == null) id = UUID.randomUUID();
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }

    public void disconnect() {
        this.status = AccountStatus.DISCONNECTED;
    }

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public String getProviderName() { return providerName; }
    public String getAccountName() { return accountName; }
    public String getAccountType() { return accountType; }
    public String getMaskedAccountNumber() { return maskedAccountNumber; }
    public String getCurrency() { return currency; }
    public AccountStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
