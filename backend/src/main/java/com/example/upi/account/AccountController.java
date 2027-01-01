package com.example.upi.account;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<AccountResponse> getAccounts(@RequestParam UUID userId) {
        return accountService.getAccounts(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse connectAccount(
            @RequestParam UUID userId,
            @Valid @RequestBody ConnectAccountRequest request) {
        return accountService.connect(userId, request);
    }

    @PutMapping("/{accountId}/disconnect")
    public AccountResponse disconnectAccount(
            @RequestParam UUID userId,
            @PathVariable UUID accountId) {
        return accountService.disconnect(userId, accountId);
    }
}
