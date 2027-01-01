package com.example.upi.integration;
import java.util.UUID;
/** Provider-neutral boundary. A real AA FIU adapter must only be added after authorized onboarding and consent. */
public interface AccountAggregatorClient {
 AccountConnectionResult connect(AccountConnectionRequest request);
}
