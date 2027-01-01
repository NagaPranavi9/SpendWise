
package com.example.upi;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class SpendWiseController {

    private final SpendWiseService service;

    public SpendWiseController(SpendWiseService service) {
        this.service = service;
    }

    private UUID user(String value) {
        try {
            return UUID.fromString(value);
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Please log in using the demo login first."
            );
        }
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "application", "SpendWise"
        );
    }

    @GetMapping("/analytics/merchants")
    public List<Map<String, Object>> merchants(
            @RequestHeader("X-User-Id") String uid,
            @RequestParam(defaultValue = "10") int limit) {
        return service.merchants(user(uid), limit);
    }

    @PostMapping("/accounts/connect")
    public Map<String, Object> connect(
            @RequestHeader("X-User-Id") String uid,
            @RequestBody Map<String, Object> body) {
        return service.connectAccount(user(uid), body);
    }

    @PostMapping("/consents/{id}/revoke")
    public Map<String, Object> revoke(
            @RequestHeader("X-User-Id") String uid,
            @PathVariable UUID id) {
        service.revokeConsent(user(uid), id);
        return Map.of(
                "message", "Consent revoked.",
                "consentId", id
        );
    }

    @GetMapping("/recurring")
    public List<Map<String, Object>> recurring(
            @RequestHeader("X-User-Id") String uid) {
        return service.recurring(user(uid));
    }

    @PostMapping("/recurring")
    public Map<String, Object> createRecurring(
            @RequestHeader("X-User-Id") String uid,
            @RequestBody Map<String, Object> body) {
        return service.createRecurring(user(uid), body);
    }

    @PatchMapping("/recurring/{id}/active")
    public Map<String, Object> recurringActive(
            @RequestHeader("X-User-Id") String uid,
            @PathVariable UUID id,
            @RequestBody Map<String, Boolean> body) {

        boolean active = Boolean.TRUE.equals(body.get("active"));

        service.setRecurringActive(user(uid), id, active);

        return Map.of(
                "id", id,
                "active", active
        );
    }

    @PostMapping(
            value = "/transactions/import/csv",
            consumes = MediaType.TEXT_PLAIN_VALUE
    )
    public Map<String, Object> importCsv(
            @RequestHeader("X-User-Id") String uid,
            @RequestBody String csv) {
        return service.importCsv(user(uid), csv);
    }
}
