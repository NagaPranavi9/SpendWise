package com.example.upi.budget;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.time.LocalDate; import java.util.List; import java.util.UUID;
@RestController @RequestMapping("/api/v1/budgets")
public class BudgetController {
 private final BudgetService service; public BudgetController(BudgetService service){this.service=service;}
 @GetMapping public List<BudgetResponse> list(@RequestParam UUID userId,@RequestParam LocalDate month){return service.list(userId,month);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public BudgetResponse create(@RequestParam UUID userId,@Valid @RequestBody BudgetRequest request){return service.create(userId,request);}
 @PutMapping("/{budgetId}") public BudgetResponse update(@RequestParam UUID userId,@PathVariable UUID budgetId,@Valid @RequestBody BudgetRequest request){return service.update(userId,budgetId,request);}
 @DeleteMapping("/{budgetId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@RequestParam UUID userId,@PathVariable UUID budgetId){service.delete(userId,budgetId);}
}
