package com.example.upi.consent;

import com.example.upi.account.Account;
import com.example.upi.account.AccountRepository;
import com.example.upi.account.AccountStatus;
import com.example.upi.common.ResourceNotFoundException;
import com.example.upi.user.User;
import com.example.upi.user.UserRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ConsentService {
    private final ConsentRepository consentRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public ConsentService(ConsentRepository consentRepository,
                          UserRepository userRepository,
                          AccountRepository accountRepository) {
        this.consentRepository = consentRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public List<ConsentResponse> getConsents(UUID userId) {
        ensureUser(userId);
        return consentRepository.findAllByUser_IdOrderByCreatedAtDesc(userId)
                .stream().map(ConsentResponse::from).toList();
    }

    public ConsentResponse create(UUID userId, CreateConsentRequest request) {
        User user = ensureUser(userId);
        Account account = accountRepository.findByIdAndUser_Id(request.accountId(), userId)
                .orElseThrow(() -> new ResourceNotFoundException("Connected account not found"));
        if (account.getStatus() != AccountStatus.CONNECTED) {
            throw new IllegalArgumentException("Consent can only be created for a connected account");
        }
        Consent consent = new Consent(user, account, request.purpose().trim(), request.validUntil());
        return ConsentResponse.from(consentRepository.save(consent));
    }

    public ConsentResponse revoke(UUID userId, UUID consentId) {
        Consent consent = consentRepository.findByIdAndUser_Id(consentId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Consent not found"));
        consent.revoke();
        return ConsentResponse.from(consentRepository.save(consent));
    }

    private User ensureUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }
}
