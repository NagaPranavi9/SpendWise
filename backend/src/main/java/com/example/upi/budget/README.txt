SpendWise budget module
Copy the budget/ directory into src/main/java/com/example/upi/.
Requires existing User entity/table app_users and UserRepository from the user module.
API: GET /api/v1/budgets?userId=<uuid>&month=2027-01-01
POST /api/v1/budgets?userId=<uuid> with {"category":"Food & Dining","limitPaise":1500000,"monthStart":"2027-01-01"}
PUT /api/v1/budgets/{budgetId}?userId=<uuid> (same JSON shape); DELETE same path.
Migration: add V6__create_budgets.sql in src/main/resources/db/migration. Do not edit already-applied migrations.
