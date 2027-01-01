package com.example.upi.integration;
import org.springframework.context.annotation.Profile; import org.springframework.stereotype.Component; import java.util.UUID;
/** Safe local adapter for portfolio demonstrations; it does not contact banks or UPI apps. */
@Component @Profile("!production-aa")
public class DemoAccountAggregatorClient implements AccountAggregatorClient {
 @Override public AccountConnectionResult connect(AccountConnectionRequest request){return new AccountConnectionResult(true,"DEMO-"+UUID.randomUUID(),"Demo connection accepted. No live financial data was accessed.");}
}
