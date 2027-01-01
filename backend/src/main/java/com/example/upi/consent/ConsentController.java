package com.example.upi.consent;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/consents")
public class ConsentController {
    private final ConsentService consentService;

    public ConsentController(ConsentService consentService) {
        this.consentService = consentService;
    }

    @GetMapping
    public List<ConsentResponse> getConsents(@RequestParam UUID userId) {
        return consentService.getConsents(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConsentResponse createConsent(@RequestParam UUID userId,
                                         @Valid @RequestBody CreateConsentRequest request) {
        return consentService.create(userId, request);
    }

    @PutMapping("/{consentId}/revoke")
    public ConsentResponse revokeConsent(@RequestParam UUID userId,
                                         @PathVariable UUID consentId) {
        return consentService.revoke(userId, consentId);
    }
}
