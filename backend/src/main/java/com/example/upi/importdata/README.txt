SpendWise CSV import module
Copy importdata/ into src/main/java/com/example/upi/. No migration required.
POST /api/v1/transactions/import/csv?userId=<uuid>, multipart/form-data field name: file.
CSV header required: accountId,merchant,category,amountPaise,direction,occurredAt. Optional: externalId,source,referenceNumber,notes.
amountPaise is an integer in paise; direction is DEBIT or CREDIT; occurredAt must be ISO-8601, e.g. 2027-01-01T10:30:00Z. source defaults to BANK_STATEMENT. accountId must belong to the user. Rows that fail validation are counted in failed; duplicate external IDs are counted in skipped. This importer uses the existing TransactionService.
