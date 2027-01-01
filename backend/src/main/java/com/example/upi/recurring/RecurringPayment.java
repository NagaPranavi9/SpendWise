package com.example.upi.recurring;
import com.example.upi.user.User; import com.example.upi.account.Account; import jakarta.persistence.*; import java.time.Instant; import java.time.LocalDate; import java.util.UUID;
@Entity @Table(name="recurring_payments")
public class RecurringPayment {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="account_id") private Account account;
 @Column(nullable=false,length=180) private String merchant; @Column(nullable=false,length=100) private String category;
 @Column(name="amount_paise",nullable=false) private long amountPaise;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private RecurringFrequency frequency;
 @Column(name="next_due_date",nullable=false) private LocalDate nextDueDate;
 @Column(nullable=false) private boolean active=true; @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
 protected RecurringPayment(){}
 public RecurringPayment(User user,Account account,String merchant,String category,long amountPaise,RecurringFrequency frequency,LocalDate nextDueDate){this.user=user;this.account=account;this.merchant=merchant;this.category=category;this.amountPaise=amountPaise;this.frequency=frequency;this.nextDueDate=nextDueDate;}
 @PrePersist void onCreate(){if(createdAt==null)createdAt=Instant.now();}
 public UUID getId(){return id;} public User getUser(){return user;} public Account getAccount(){return account;} public String getMerchant(){return merchant;} public String getCategory(){return category;} public long getAmountPaise(){return amountPaise;} public RecurringFrequency getFrequency(){return frequency;} public LocalDate getNextDueDate(){return nextDueDate;} public boolean isActive(){return active;} public void update(String merchant,String category,long amountPaise,RecurringFrequency frequency,LocalDate due){this.merchant=merchant;this.category=category;this.amountPaise=amountPaise;this.frequency=frequency;this.nextDueDate=due;} public void setActive(boolean active){this.active=active;}
}
