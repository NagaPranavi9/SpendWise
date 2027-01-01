package com.example.upi.recurring;
import com.example.upi.account.AccountRepository; import com.example.upi.common.ResourceNotFoundException; import com.example.upi.user.UserRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List; import java.util.UUID;
@Service @Transactional(readOnly=true)
public class RecurringPaymentService {
 private final RecurringPaymentRepository recurring; private final UserRepository users; private final AccountRepository accounts;
 public RecurringPaymentService(RecurringPaymentRepository recurring,UserRepository users,AccountRepository accounts){this.recurring=recurring;this.users=users;this.accounts=accounts;}
 public List<RecurringPaymentResponse> list(UUID userId){return recurring.findAllByUserIdOrderByNextDueDateAsc(userId).stream().map(RecurringPaymentResponse::from).toList();}
 @Transactional public RecurringPaymentResponse create(UUID userId,RecurringPaymentRequest req){var user=users.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found")); var account=req.accountId()==null?null:accounts.findById(req.accountId()).filter(a->a.getUser().getId().equals(userId)).orElseThrow(()->new ResourceNotFoundException("Connected account not found")); return RecurringPaymentResponse.from(recurring.save(new RecurringPayment(user,account,req.merchant().trim(),req.category().trim(),req.amountPaise(),req.frequency(),req.nextDueDate())));}
 @Transactional public RecurringPaymentResponse update(UUID userId,UUID id,RecurringPaymentRequest req){RecurringPayment r=find(userId,id); r.update(req.merchant().trim(),req.category().trim(),req.amountPaise(),req.frequency(),req.nextDueDate());return RecurringPaymentResponse.from(r);}
 @Transactional public RecurringPaymentResponse setActive(UUID userId,UUID id,boolean active){RecurringPayment r=find(userId,id);r.setActive(active);return RecurringPaymentResponse.from(r);}
 @Transactional public void delete(UUID userId,UUID id){recurring.delete(find(userId,id));}
 private RecurringPayment find(UUID userId,UUID id){return recurring.findByIdAndUserId(id,userId).orElseThrow(()->new ResourceNotFoundException("Recurring payment not found"));}
}
