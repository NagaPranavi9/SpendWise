import { api, queryString } from '../lib/api';
import type { Account } from '../types/api';

export interface ConnectAccountRequest {
  provider: string;
  accountName: string;
  accountNumberMasked?: string;
  accountType?: string;
}

export const accountService = {
  list: (userId: string) => api.get<Account[]>(`/accounts${queryString({ userId })}`),
  connect: (userId: string, request: ConnectAccountRequest) =>
    api.post<Account>(`/accounts${queryString({ userId })}`, request),
  disconnect: (accountId: string, userId: string) =>
    api.put<Account>(`/accounts/${encodeURIComponent(accountId)}/disconnect${queryString({ userId })}`),
};
