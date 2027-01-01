import { api, queryString } from '../lib/api';
import type { Consent } from '../types/api';

export interface CreateConsentRequest {
  accountId?: string;
  purpose: string;
  expiresAt?: string;
}

export const consentService = {
  list: (userId: string) => api.get<Consent[]>(`/consents${queryString({ userId })}`),
  create: (userId: string, request: CreateConsentRequest) =>
    api.post<Consent>(`/consents${queryString({ userId })}`, request),
  revoke: (consentId: string, userId: string) =>
    api.put<Consent>(`/consents/${encodeURIComponent(consentId)}/revoke${queryString({ userId })}`),
};
