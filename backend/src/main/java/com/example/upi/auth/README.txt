SpendWise auth folder

Copy this entire auth folder into:
backend/src/main/java/com/example/upi/

The Java files declare package com.example.upi.auth.

Demo endpoint:
POST http://localhost:8080/api/v1/auth/demo-login
Content-Type: application/json

{
  "mobileNumber": "9876543210",
  "otp": "123456"
}

This is a portfolio/demo login only. The OTP is fixed and the returned UUID is
not a signed JWT and is not validated by Spring Security. Do not use this as
production authentication. Real OTP delivery, persistent users, token signing,
expiry enforcement and authorization must be implemented before production.

Requires Spring Web and Jakarta Validation dependencies.
