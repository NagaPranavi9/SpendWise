SpendWise integration boundary
Copy integration/ into src/main/java/com/example/upi/. No migration required.
POST /api/v1/integrations/account-aggregator/connect-demo with JSON: {"userId":"<uuid>","providerName":"Demo Bank","accountName":"Savings Account","accountType":"SAVINGS","maskedAccountNumber":"XXXX1234","currency":"INR"}.
This is a provider-neutral adapter boundary with a local demo implementation. It does not connect to PhonePe, Google Pay, banks, or a real Account Aggregator. Real AA integration requires appropriate FIU onboarding, FIP support and customer consent. The demo adapter is active unless Spring profile production-aa is enabled; configure a real implementation before enabling that profile.
