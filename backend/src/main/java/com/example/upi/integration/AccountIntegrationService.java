package com.example.upi.integration;
import com.example.upi.account.Account; import com.example.upi.account.AccountRepository; import com.example.upi.common.ResourceNotFoundException; import com.example.upi.user.UserRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class AccountIntegrationService {
 private final AccountAggregatorClient client; private final UserRepository users; private final AccountRepository accounts;
 public AccountIntegrationService(AccountAggregatorClient client,UserRepository users,AccountRepository accounts){this.client=client;this.users=users;this.accounts=accounts;}
 @Transactional public AccountConnectionResult connect(AccountConnectionRequest request){var user=users.findById(request.userId()).orElseThrow(()->new ResourceNotFoundException("User not found")); AccountConnectionResult result=client.connect(request); if(!result.accepted())return result; accounts.save(new Account(user,request.providerName(),request.accountName(),request.accountType(),request.maskedAccountNumber(),request.currency())); return result;}
}
