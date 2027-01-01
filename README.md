# SpendWise — complete portfolio demo

SpendWise is a personal-finance dashboard prototype. It combines demo account connections, transaction management, spending analytics, budgets, recurring payment tracking and CSV import in one interface.

**Data and integration disclaimer:** Login is a demo flow (OTP `123456`), account connections are simulated, and seeded transactions are synthetic. This project does not connect to PhonePe, Google Pay, banks or an Account Aggregator. Never enter a real UPI PIN, banking password or payment OTP. Real bank-data access requires an authorised Account Aggregator/FIU arrangement and customer consent.

## Stack
- Java 21, Spring Boot 3.5, JDBC, PostgreSQL, Flyway
- Expo / React Native / TypeScript
- Navy and teal fintech UI

## 1. Database

Option A — local PostgreSQL:

Create a database named `spendwise_full_db` in pgAdmin:
```sql
CREATE DATABASE spendwise_full_db;
```

Option B — Docker:
```powershell
docker compose up -d postgres
```
Docker defaults: database `spendwise_full_db`, user `postgres`, password `postgres`.

## 2. Configure backend

Edit `backend/src/main/resources/application.yml` or set environment variables:
- `DATABASE_URL` (default `jdbc:postgresql://localhost:5432/spendwise_full_db`)
- `DATABASE_USERNAME` (default `postgres`)
- `DATABASE_PASSWORD` (default `postgres`)

The first Flyway migration creates the complete schema. It deliberately does not baseline or modify an existing non-empty schema. Use a new empty database for a clean install. Do not manually run the migration SQL and then run Flyway against that same database.

## 3. Run backend (Windows PowerShell)

Open the `backend` folder in IntelliJ as a Gradle project. If your existing project has `gradlew.bat`, copy that wrapper and its `gradle/wrapper` directory into this backend folder. Then run:
```powershell
.\gradlew.bat clean test
.\gradlew.bat bootRun
```

Alternatively, if Gradle is installed:
```powershell
gradle clean test
gradle bootRun
```

Backend: `http://localhost:8080`
Health: `http://localhost:8080/api/v1/health`

## 4. Run frontend

Open a second PowerShell window:
```powershell
cd frontend
npm install
npx expo start --web --clear
```
Open `http://localhost:8081`.

For a physical phone, set `EXPO_PUBLIC_API_URL` to `http://YOUR_COMPUTER_LAN_IP:8080/api/v1` before starting Expo; `localhost` on a phone refers to the phone itself.

## 5. Demo login

- Mobile: any 10-digit number
- OTP: `123456`

The first login seeds synthetic transactions and one demo bank account. The returned user ID is stored in app memory and sent as `X-User-Id` on subsequent API requests. This is a portfolio-only identity mechanism, not production authentication.

## Frontend/API coverage

The UI calls every API documented in `docs/API.md`: health, demo login, transaction list/create/import, analytics summary/monthly/merchants, account list/connect, consent list/revoke, budget list/create/update/delete, and recurring list/create/activate/deactivate.

## Tests and current validation status

A Spring Boot context-load test is included. Run `gradlew test` against a reachable PostgreSQL instance. This generated package has not been built against your local Windows/Java/PostgreSQL environment in this session; run the commands above and share the first compiler/runtime error if one appears. The CSV parser intentionally supports simple CSV rows only; it does not yet implement RFC 4180 quoted-field parsing.

## Structure

```text
backend/
  src/main/java/com/example/upi/
    SpendWiseApplication.java
    SpendWiseController.java
    SpendWiseService.java
    config/WebConfig.java
    common/ApiExceptionHandler.java
  src/main/resources/db/migration/V1__initial_schema.sql
frontend/
  app/index.tsx
  app/_layout.tsx
  src/lib/api.ts
  package.json
  app.json
  tsconfig.json
docs/API.md
```
