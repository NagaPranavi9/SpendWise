package com.example.upi.budget;

import com.example.upi.user.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "budgets", uniqueConstraints = @UniqueConstraint(name="uk_budget_user_category_month", columnNames={"user_id","category","month_start"}))
public class Budget {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="user_id", nullable=false) private User user;
 @Column(nullable=false,length=100) private String category;
 @Column(name="limit_paise",nullable=false) private long limitPaise;
 @Column(name="month_start",nullable=false) private LocalDate monthStart;
 @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
 protected Budget() {}
 public Budget(User user,String category,long limitPaise,LocalDate monthStart){this.user=user;this.category=category;this.limitPaise=limitPaise;this.monthStart=monthStart;}
 @PrePersist void onCreate(){if(createdAt==null)createdAt=Instant.now();}
 public UUID getId(){return id;} public User getUser(){return user;} public String getCategory(){return category;} public long getLimitPaise(){return limitPaise;} public LocalDate getMonthStart(){return monthStart;} public void update(long limitPaise){this.limitPaise=limitPaise;}
}
