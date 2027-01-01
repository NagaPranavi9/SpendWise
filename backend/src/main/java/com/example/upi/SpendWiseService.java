package com.example.upi;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.sql.Timestamp;
import java.time.*;
import java.util.*;

@Service
public class SpendWiseService {
    private final JdbcTemplate jdbc;
    public SpendWiseService(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public Map<String,Object> login(String mobile, String otp) {
        if (mobile == null || !mobile.matches("[0-9]{10}")) throw new IllegalArgumentException("Enter a valid 10-digit mobile number.");
        if (!"123456".equals(otp)) throw new IllegalArgumentException("For demo login, use OTP 123456.");
        List<Map<String,Object>> rows = jdbc.queryForList("SELECT id, mobile, display_name FROM app_users WHERE mobile=?", mobile);
        UUID userId;
        if (rows.isEmpty()) {
            userId = UUID.randomUUID();
            jdbc.update("INSERT INTO app_users(id,mobile,display_name) VALUES (?,?,?)", userId, mobile, "SpendWise User");
            seedTransactions(userId);
        } else userId = (UUID) rows.get(0).get("id");
        return Map.of("userId", userId, "mobile", mobile, "displayName", "SpendWise User", "demo", true, "message", "Demo login successful. This is not production OTP authentication.");
    }

    private void seedTransactions(UUID userId) {
        jdbc.update("INSERT INTO accounts(id,user_id,provider,account_name,account_ref,account_type,connection_status,last_synced_at) VALUES (?,?,?,?,?,?,?,?)",
                UUID.randomUUID(), userId, "Demo Bank", "Primary demo account", "DEMO-001", "BANK", "CONNECTED", Timestamp.from(Instant.now()));
        addTransaction(userId,"DEMO-001","DEMO","Salary","Income",8500000,"CREDIT",LocalDate.now().withDayOfMonth(1).atTime(10,0));
        addTransaction(userId,"DEMO-001","DEMO","DMart","Groceries",164900,"DEBIT",LocalDateTime.now().minusDays(2));
        addTransaction(userId,"DEMO-001","DEMO","Netflix","Entertainment",64900,"DEBIT",LocalDateTime.now().minusDays(4));
        addTransaction(userId,"DEMO-001","DEMO","Uber","Transport",18900,"DEBIT",LocalDateTime.now().minusDays(1));
        addTransaction(userId,"DEMO-001","DEMO","Swiggy","Food & Dining",42500,"DEBIT",LocalDateTime.now().minusHours(5));
    }
    private void addTransaction(UUID userId,String account,String source,String merchant,String category,long amount,String direction,LocalDateTime at) {
        jdbc.update("INSERT INTO transactions(id,user_id,account_ref,external_id,source,merchant,category,amount_paise,direction,occurred_at) VALUES (?,?,?,?,?,?,?,?,?,?)",
                UUID.randomUUID(),userId,account,UUID.randomUUID().toString(),source,merchant,category,amount,direction,Timestamp.valueOf(at));
    }

    public List<Map<String,Object>> transactions(UUID userId, String search, String category, String direction, int limit, int offset) {
        StringBuilder sql = new StringBuilder("SELECT id,external_id,account_ref,source,merchant,category,amount_paise,direction,occurred_at FROM transactions WHERE user_id=?");
        List<Object> args = new ArrayList<>(); args.add(userId);
        if (search != null && !search.isBlank()) { sql.append(" AND (LOWER(merchant) LIKE ? OR LOWER(category) LIKE ?)"); args.add("%"+search.toLowerCase()+"%"); args.add("%"+search.toLowerCase()+"%"); }
        if (category != null && !category.isBlank()) { sql.append(" AND category=?"); args.add(category); }
        if (direction != null && !direction.isBlank()) { sql.append(" AND direction=?"); args.add(direction.toUpperCase()); }
        sql.append(" ORDER BY occurred_at DESC LIMIT ? OFFSET ?"); args.add(Math.max(1,Math.min(limit,200))); args.add(Math.max(offset,0));
        return jdbc.queryForList(sql.toString(), args.toArray());
    }
    public Map<String,Object> createTransaction(UUID userId, Map<String,Object> body) {
        String direction = String.valueOf(body.getOrDefault("direction","DEBIT")).toUpperCase();
        if (!List.of("DEBIT","CREDIT").contains(direction)) throw new IllegalArgumentException("direction must be DEBIT or CREDIT");
        long amount = Long.parseLong(String.valueOf(body.get("amountPaise")));
        if (amount <= 0) throw new IllegalArgumentException("amountPaise must be greater than zero");
        String account = String.valueOf(body.getOrDefault("accountRef","MANUAL"));
        String source = String.valueOf(body.getOrDefault("source","MANUAL"));
        String externalId = String.valueOf(body.getOrDefault("externalId",UUID.randomUUID()));
        String merchant = required(body,"merchant"); String category = required(body,"category");
        LocalDateTime occurredAt = LocalDateTime.parse(String.valueOf(body.getOrDefault("occurredAt",LocalDateTime.now().toString())));
        UUID id = UUID.randomUUID();
        jdbc.update("INSERT INTO transactions(id,user_id,account_ref,external_id,source,merchant,category,amount_paise,direction,occurred_at) VALUES (?,?,?,?,?,?,?,?,?,?)", id,userId,account,externalId,source,merchant,category,amount,direction,Timestamp.valueOf(occurredAt));
        return jdbc.queryForMap("SELECT * FROM transactions WHERE id=?",id);
    }
    private String required(Map<String,Object> body,String key) { String v=String.valueOf(body.getOrDefault(key,"")).trim(); if(v.isEmpty()||v.equals("null")) throw new IllegalArgumentException(key+" is required"); return v; }

    public Map<String,Object> summary(UUID userId) {
        Map<String,Object> totals = jdbc.queryForMap("SELECT COALESCE(SUM(CASE WHEN direction='CREDIT' THEN amount_paise ELSE 0 END),0) income, COALESCE(SUM(CASE WHEN direction='DEBIT' THEN amount_paise ELSE 0 END),0) expense, COUNT(*) transaction_count FROM transactions WHERE user_id=?",userId);
        List<Map<String,Object>> categories = jdbc.queryForList("SELECT category, SUM(amount_paise) amount_paise FROM transactions WHERE user_id=? AND direction='DEBIT' GROUP BY category ORDER BY amount_paise DESC",userId);
        return Map.of("currency","INR","incomePaise",totals.get("income"),"expensePaise",totals.get("expense"),"transactionCount",totals.get("transaction_count"),"byCategory",categories);
    }
    public List<Map<String,Object>> monthly(UUID userId,int months) {
        return jdbc.queryForList("SELECT TO_CHAR(DATE_TRUNC('month',occurred_at),'YYYY-MM') month, COALESCE(SUM(amount_paise) FILTER (WHERE direction='CREDIT'),0) income_paise, COALESCE(SUM(amount_paise) FILTER (WHERE direction='DEBIT'),0) expense_paise FROM transactions WHERE user_id=? AND occurred_at >= NOW() - (? * INTERVAL '1 month') GROUP BY DATE_TRUNC('month',occurred_at) ORDER BY DATE_TRUNC('month',occurred_at)",userId,Math.max(1,Math.min(months,24)));
    }
    public List<Map<String,Object>> merchants(UUID userId,int limit) {
        return jdbc.queryForList("SELECT merchant,category,COUNT(*) transaction_count,SUM(amount_paise) total_spent_paise,MAX(occurred_at) last_transaction_at FROM transactions WHERE user_id=? AND direction='DEBIT' GROUP BY merchant,category ORDER BY total_spent_paise DESC LIMIT ?",userId,Math.max(1,Math.min(limit,50)));
    }
    public List<Map<String,Object>> accounts(UUID userId) { return jdbc.queryForList("SELECT id,provider,account_name,account_ref,account_type,connection_status,last_synced_at,created_at FROM accounts WHERE user_id=? ORDER BY created_at DESC",userId); }
    @Transactional public Map<String,Object> connectAccount(UUID userId,Map<String,Object> body) {
        String provider=required(body,"provider"), name=required(body,"accountName"); String ref=String.valueOf(body.getOrDefault("accountRef",provider.toUpperCase().replaceAll("[^A-Z0-9]","-")+"-"+UUID.randomUUID().toString().substring(0,8)));
        UUID id=UUID.randomUUID(); jdbc.update("INSERT INTO accounts(id,user_id,provider,account_name,account_ref,account_type,connection_status,last_synced_at) VALUES (?,?,?,?,?,'BANK','CONNECTED',?)",id,userId,provider,name,ref,Timestamp.from(Instant.now()));
        UUID consentId=UUID.randomUUID(); jdbc.update("INSERT INTO consents(id,account_id,purpose,status,valid_until) VALUES (?,?,?,'ACTIVE',?)",consentId,id,"Demo spending analytics",Timestamp.from(Instant.now().plus(Duration.ofDays(90))));
        return jdbc.queryForMap("SELECT * FROM accounts WHERE id=?",id);
    }
    public List<Map<String,Object>> consents(UUID userId) { return jdbc.queryForList("SELECT c.id,c.account_id,a.account_name,a.provider,c.purpose,c.status,c.valid_until,c.created_at,c.revoked_at FROM consents c JOIN accounts a ON a.id=c.account_id WHERE a.user_id=? ORDER BY c.created_at DESC",userId); }
    public void revokeConsent(UUID userId,UUID consentId) { int changed=jdbc.update("UPDATE consents SET status='REVOKED',revoked_at=NOW() WHERE id=? AND account_id IN (SELECT id FROM accounts WHERE user_id=?)",consentId,userId); if(changed==0) throw new IllegalArgumentException("Consent not found."); }
    public List<Map<String,Object>> budgets(UUID userId) { return jdbc.queryForList("SELECT id,category,limit_paise,month FROM budgets WHERE user_id=? ORDER BY month DESC,category",userId); }
    public Map<String,Object> saveBudget(UUID userId,Map<String,Object> body,UUID id) {
        String category=required(body,"category"); long limit=Long.parseLong(String.valueOf(body.get("limitPaise"))); if(limit<=0) throw new IllegalArgumentException("limitPaise must be positive"); LocalDate month=LocalDate.parse(String.valueOf(body.getOrDefault("month",LocalDate.now().withDayOfMonth(1).toString()))).withDayOfMonth(1);
        UUID key=id==null?UUID.randomUUID():id;
        if(id==null) jdbc.update("INSERT INTO budgets(id,user_id,category,limit_paise,month) VALUES (?,?,?,?,?)",key,userId,category,limit,month);
        else {int n=jdbc.update("UPDATE budgets SET category=?,limit_paise=?,month=? WHERE id=? AND user_id=?",category,limit,month,key,userId); if(n==0) throw new IllegalArgumentException("Budget not found.");}
        return jdbc.queryForMap("SELECT * FROM budgets WHERE id=?",key);
    }
    public void deleteBudget(UUID userId,UUID id) { if(jdbc.update("DELETE FROM budgets WHERE id=? AND user_id=?",id,userId)==0) throw new IllegalArgumentException("Budget not found."); }
    public List<Map<String,Object>> recurring(UUID userId) { return jdbc.queryForList("SELECT id,merchant,category,amount_paise,frequency,next_due_date,active FROM recurring_payments WHERE user_id=? ORDER BY next_due_date",userId); }
    public Map<String,Object> createRecurring(UUID userId,Map<String,Object> body) {
        String merchant=required(body,"merchant"),category=required(body,"category"),frequency=String.valueOf(body.getOrDefault("frequency","MONTHLY")).toUpperCase(); if(!List.of("WEEKLY","MONTHLY","YEARLY").contains(frequency)) throw new IllegalArgumentException("frequency must be WEEKLY, MONTHLY or YEARLY");
        long amount=Long.parseLong(String.valueOf(body.get("amountPaise"))); if(amount<=0) throw new IllegalArgumentException("amountPaise must be positive"); LocalDate due=LocalDate.parse(String.valueOf(body.getOrDefault("nextDueDate",LocalDate.now().plusMonths(1).toString()))); UUID id=UUID.randomUUID();
        jdbc.update("INSERT INTO recurring_payments(id,user_id,merchant,category,amount_paise,frequency,next_due_date) VALUES (?,?,?,?,?,?,?)",id,userId,merchant,category,amount,frequency,due); return jdbc.queryForMap("SELECT * FROM recurring_payments WHERE id=?",id);
    }
    public void setRecurringActive(UUID userId,UUID id,boolean active) { if(jdbc.update("UPDATE recurring_payments SET active=? WHERE id=? AND user_id=?",active,id,userId)==0) throw new IllegalArgumentException("Recurring payment not found."); }
    @Transactional public Map<String,Object> importCsv(UUID userId,String csv) {
        String[] lines=csv.split("\\R"); if(lines.length<2) throw new IllegalArgumentException("CSV must include a header and at least one row.");
        int imported=0,duplicates=0,failed=0;
        for(int i=1;i<lines.length;i++) { if(lines[i].isBlank()) continue; try { String[] c=lines[i].split(",",-1); if(c.length<8) throw new IllegalArgumentException(); String external=c[0].trim(),account=c[1].trim(),source=c[2].trim(),merchant=c[3].trim(),category=c[4].trim(); long amount=Long.parseLong(c[5].trim()); String direction=c[6].trim().toUpperCase(); LocalDateTime at=LocalDateTime.parse(c[7].trim());
                if(external.isEmpty()||merchant.isEmpty()||category.isEmpty()||amount<=0||!List.of("DEBIT","CREDIT").contains(direction)) throw new IllegalArgumentException();
                int n=jdbc.update("INSERT INTO transactions(id,user_id,account_ref,external_id,source,merchant,category,amount_paise,direction,occurred_at) VALUES (?,?,?,?,?,?,?,?,?,?) ON CONFLICT (user_id,source,external_id,account_ref) DO NOTHING",UUID.randomUUID(),userId,account,external,source,merchant,category,amount,direction,Timestamp.valueOf(at)); if(n==1) imported++; else duplicates++;
            } catch(Exception ex) { failed++; } }
        return Map.of("imported",imported,"duplicates",duplicates,"failed",failed,"totalRows",lines.length-1);
    }
}
