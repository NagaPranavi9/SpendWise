package com.example.upi.merchant;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @GetMapping
    public List<MerchantSummary> getTopMerchants(
            @RequestParam UUID userId,
            @RequestParam(defaultValue = "10") int limit) {
        return merchantService.getTopMerchants(userId, limit);
    }

    @GetMapping("/{merchantName}/summary")
    public MerchantSummary getMerchantSummary(
            @RequestParam UUID userId,
            @PathVariable String merchantName) {
        return merchantService.getMerchantSummary(userId, merchantName);
    }
}
