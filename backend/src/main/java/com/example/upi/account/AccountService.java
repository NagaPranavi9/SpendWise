package com.example.upi.account;

import com.example.upi.common.DuplicateResourceException;
import com.example.upi.common.ResourceNotFoundException;
import com.example.upi.user.User;
import com.example.upi.user.UserRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAccounts(UUID userId) {
        ensureUserExists(userId);
        return accountRepository.findAllByUser_IdOrderByCreatedAtDesc(userId)
                .stream().map(AccountResponse::from).toList();
    }

    public AccountResponse connect(UUID userId, ConnectAccountRequest request) {
        User user = ensureUserExists(userId);
        String provider = request.providerName().trim();
        String maskedNumber = request.maskedAccountNumber().trim();

        if (accountRepository.existsByUser_IdAndProviderNameAndMaskedAccountNumber(
                userId, provider, maskedNumber)) {
            throw new DuplicateResourceException("This account is already connected");
        }

        Account account = new Account(
                user, provider, request.accountName().trim(), request.accountType().trim(),
                maskedNumber, request.currency().trim()
        );
        return AccountResponse.from(accountRepository.save(account));
    }

    public AccountResponse disconnect(UUID userId, UUID accountId) {
        Account account = accountRepository.findByIdAndUser_Id(accountId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Connected account not found"));
        account.disconnect();
        return AccountResponse.from(accountRepository.save(account));
    }

    private User ensureUserExists(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }
}
