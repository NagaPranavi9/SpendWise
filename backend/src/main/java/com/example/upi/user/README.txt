SpendWise user module
=====================

Copy the user folder into:
backend/src/main/java/com/example/upi/

This module provides:
- GET    /api/v1/users/{userId}
- GET    /api/v1/users/by-mobile?mobile=9876543210
- POST   /api/v1/users
- PUT    /api/v1/users/{userId}/profile

POST request example:
{
  "fullName": "Demo User",
  "mobile": "9876543210",
  "email": "demo@example.com"
}

PUT profile request example:
{
  "fullName": "Demo User",
  "email": "demo@example.com"
}

Database requirement:
The module expects an app_users table with columns:
id UUID PRIMARY KEY,
full_name VARCHAR(120) NOT NULL,
mobile VARCHAR(20) NOT NULL UNIQUE,
email VARCHAR(180) UNIQUE NULL,
created_at TIMESTAMPTZ NOT NULL,
updated_at TIMESTAMPTZ NOT NULL.

Add this table through a NEW Flyway migration (for example V2__create_app_users.sql)
if it is not already present. Do not edit a migration that has already been applied.

Dependencies expected: Spring Web, Spring Data JPA, Spring Validation, and the
common exceptions from the SpendWise common module.

This module is not yet wired to demo-login. Authentication integration should
use UserService to find or create the user after the demo OTP check is successful.
