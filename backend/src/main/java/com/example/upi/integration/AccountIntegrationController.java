package com.example.upi.integration;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/integrations/account-aggregator") public class AccountIntegrationController {
 private final AccountIntegrationService service; public AccountIntegrationController(AccountIntegrationService service){this.service=service;}
 @PostMapping("/connect-demo") @ResponseStatus(HttpStatus.CREATED) public AccountConnectionResult connectDemo(@Valid @RequestBody AccountConnectionRequest request){return service.connect(request);}
}
