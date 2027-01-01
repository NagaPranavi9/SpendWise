import { api, queryString } from '../lib/api';
import type { MerchantSummary, MonthlySpending, SpendingSummary } from '../types/api';

export const analyticsService = {
  summary: (userId?: string) =>
    api.get<SpendingSummary>(`/analytics/summary${queryString({ userId })}`),
  monthly: (months = 6, userId?: string) =>
    api.get<MonthlySpending[]>(`/analytics/monthly${queryString({ months, userId })}`),
  categories: (userId?: string) =>
    api.get<Record<string, number>>(`/analytics/categories${queryString({ userId })}`),
  merchants: (limit = 10, userId?: string) =>
    api.get<MerchantSummary[]>(`/merchants${queryString({ limit, userId })}`),
};
