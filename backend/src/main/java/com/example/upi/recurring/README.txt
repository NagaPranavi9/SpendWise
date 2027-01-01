SpendWise recurring payment module
Copy recurring/ into src/main/java/com/example/upi/.
Requires existing User, UserRepository, Account, AccountRepository and common exceptions.
Endpoints: GET/POST /api/v1/recurring-payments?userId=<uuid>; PUT /api/v1/recurring-payments/{id}?userId=<uuid>; PATCH /api/v1/recurring-payments/{id}/active?userId=<uuid>&value=true|false; DELETE same id path.
Migration: V7__create_recurring_payments.sql. Add to db/migration; do not edit prior migrations.
