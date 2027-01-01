import { api, queryString } from '../lib/api';
import type { Budget } from '../types/api';

export interface SaveBudgetRequest {
  categoryId: string;
  amountPaise: number;
  period: string;
  startDate?: string;
  endDate?: string;
}

export const budgetService = {
  list: (userId: string) => api.get<Budget[]>(`/budgets${queryString({ userId })}`),
  create: (userId: string, request: SaveBudgetRequest) =>
    api.post<Budget>(`/budgets${queryString({ userId })}`, request),
  update: (id: string, request: Partial<SaveBudgetRequest>) =>
    api.put<Budget>(`/budgets/${encodeURIComponent(id)}`, request),
  remove: (id: string) => api.delete<void>(`/budgets/${encodeURIComponent(id)}`),
};
