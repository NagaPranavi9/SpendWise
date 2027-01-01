export interface ApiError {
  timestamp?: string;
  status?: number;
  error?: string;
  message?: string;
  path?: string;
  details?: Record<string, string>;
}

export interface PageResponse<T> {
  content: T[];
  totalElements?: number;
  totalPages?: number;
  number?: number;
  size?: number;
}

export type TransactionDirection = 'DEBIT' | 'CREDIT';
export type TransactionSource = 'UPI' | 'BANK' | 'CARD' | 'CASH' | 'CSV' | string;

export interface Transaction {
  id: string;
  externalId?: string;
  accountRef?: string;
  source: TransactionSource;
  merchant: string;
  category: string;
  amountPaise: number;
  direction: TransactionDirection;
  occurredAt: string;
  note?: string;
}

export interface CreateTransactionRequest {
  accountRef: string;
  source: TransactionSource;
  merchant: string;
  category: string;
  amountPaise: number;
  direction: TransactionDirection;
  occurredAt: string;
  note?: string;
}

export interface Account {
  id: string;
  userId?: string;
  provider?: string;
  accountName?: string;
  accountNumberMasked?: string;
  accountType?: string;
  status?: string;
  currency?: string;
}

export interface Consent {
  id: string;
  userId: string;
  accountId?: string;
  purpose?: string;
  status: string;
  createdAt?: string;
  expiresAt?: string;
}

export interface Category {
  id: string;
  name: string;
  type?: string;
  color?: string;
  icon?: string;
}

export interface Budget {
  id: string;
  userId?: string;
  categoryId?: string;
  categoryName?: string;
  amountPaise: number;
  spentPaise?: number;
  period?: string;
  startDate?: string;
  endDate?: string;
}


export interface RecurringPayment {
  id: string;
  accountId: string | null;
  merchant: string;
  category: string;
  amountPaise: number;
  frequency: string;
  nextDueDate: string;
  active: boolean;
}


export interface SpendingSummary {
  currency?: string;
  incomePaise: number;
  expensePaise: number;
  balancePaise?: number;
  transactionCount: number;
  byCategoryPaise?: Record<string, number>;
}

export interface MonthlySpending {
  month: string;
  incomePaise?: number;
  expensePaise?: number;
  amountPaise?: number;
}

export interface MerchantSummary {
  merchant: string;
  totalAmountPaise: number;
  transactionCount: number;
}
