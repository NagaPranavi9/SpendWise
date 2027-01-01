
import { api, queryString } from '../lib/api';
import type { RecurringPayment } from '../types/api';

export interface SaveRecurringRequest {
  accountId?: string;
  merchant: string;
  amountPaise: number;
  frequency: string;
  nextDueDate: string;
  category: string;
}

export const recurringService = {
  list: (userId: string) =>
    api.get<RecurringPayment[]>(
      `/recurring-payments${queryString({ userId })}`,
    ),

  create: (userId: string, request: SaveRecurringRequest) =>
    api.post<RecurringPayment>(
      `/recurring-payments${queryString({ userId })}`,
      request,
    ),

  update: (
    id: string,
    userId: string,
    request: SaveRecurringRequest,
  ) =>
    api.put<RecurringPayment>(
      `/recurring-payments/${encodeURIComponent(id)}${queryString({ userId })}`,
      request,
    ),

  setActive: (id: string, userId: string, active: boolean) =>
    api.patch<RecurringPayment>(
      `/recurring-payments/${encodeURIComponent(id)}/active${queryString({
        userId,
        value: active,
      })}`,
    ),

  remove: (id: string, userId: string) =>
    api.delete<void>(
      `/recurring-payments/${encodeURIComponent(id)}${queryString({ userId })}`,
    ),
};
