package com.example.upi.budget;
import com.example.upi.common.DuplicateResourceException; import com.example.upi.common.ResourceNotFoundException; import com.example.upi.user.UserRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.time.LocalDate; import java.util.List; import java.util.UUID;
@Service @Transactional(readOnly=true)
public class BudgetService {
 private final BudgetRepository budgets; private final UserRepository users;
 public BudgetService(BudgetRepository budgets,UserRepository users){this.budgets=budgets;this.users=users;}
 public List<BudgetResponse> list(UUID userId,LocalDate month){return budgets.findAllByUserIdAndMonthStartOrderByCategoryAsc(userId,month.withDayOfMonth(1)).stream().map(BudgetResponse::from).toList();}
 @Transactional public BudgetResponse create(UUID userId,BudgetRequest request){var user=users.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found")); LocalDate month=request.monthStart().withDayOfMonth(1); String category=request.category().trim(); if(budgets.existsByUserIdAndCategoryIgnoreCaseAndMonthStart(userId,category,month))throw new DuplicateResourceException("A budget already exists for this category and month"); return BudgetResponse.from(budgets.save(new Budget(user,category,request.limitPaise(),month)));}
 @Transactional public BudgetResponse update(UUID userId,UUID budgetId,BudgetRequest request){Budget b=budgets.findByIdAndUserId(budgetId,userId).orElseThrow(()->new ResourceNotFoundException("Budget not found")); if(!b.getCategory().equalsIgnoreCase(request.category().trim())||!b.getMonthStart().equals(request.monthStart().withDayOfMonth(1)))throw new IllegalArgumentException("Category and month cannot be changed; delete and recreate the budget"); b.update(request.limitPaise()); return BudgetResponse.from(b);}
 @Transactional public void delete(UUID userId,UUID budgetId){budgets.delete(budgets.findByIdAndUserId(budgetId,userId).orElseThrow(()->new ResourceNotFoundException("Budget not found")));}
}
