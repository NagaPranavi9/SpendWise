import { api, queryString } from '../lib/api';
import type { CreateTransactionRequest, Transaction } from '../types/api';

export interface TransactionFilters {
  userId?: string;
  from?: string;
  to?: string;
  category?: string;
  direction?: string;
  search?: string;
  page?: number;
  size?: number;
}

export const transactionService = {
  list: (filters: TransactionFilters = {}) =>
    api.get<Transaction[]>(
      `/transactions${queryString({
        ...filters,
      })}`,
    ),
  getById: (id: string) => api.get<Transaction>(`/transactions/${encodeURIComponent(id)}`),
  create: (request: CreateTransactionRequest) =>
    api.post<Transaction>('/transactions', request),
  update: (id: string, request: Partial<CreateTransactionRequest>) =>
    api.put<Transaction>(`/transactions/${encodeURIComponent(id)}`, request),
  remove: (id: string) =>
    api.delete<void>(`/transactions/${encodeURIComponent(id)}`),
};
