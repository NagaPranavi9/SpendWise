package com.example.upi.recurring;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.UUID;
@RestController @RequestMapping("/api/v1/recurring-payments")
public class RecurringPaymentController {
 private final RecurringPaymentService service; public RecurringPaymentController(RecurringPaymentService service){this.service=service;}
 @GetMapping public List<RecurringPaymentResponse> list(@RequestParam UUID userId){return service.list(userId);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public RecurringPaymentResponse create(@RequestParam UUID userId,@Valid @RequestBody RecurringPaymentRequest req){return service.create(userId,req);}
 @PutMapping("/{id}") public RecurringPaymentResponse update(@RequestParam UUID userId,@PathVariable UUID id,@Valid @RequestBody RecurringPaymentRequest req){return service.update(userId,id,req);}
 @PatchMapping("/{id}/active") public RecurringPaymentResponse active(@RequestParam UUID userId,@PathVariable UUID id,@RequestParam boolean value){return service.setActive(userId,id,value);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@RequestParam UUID userId,@PathVariable UUID id){service.delete(userId,id);}
}
