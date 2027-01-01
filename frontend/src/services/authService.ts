import { api } from '../lib/api';

export interface DemoLoginRequest {
  mobile: string;
  otp: string;
}

export interface AuthResponse {
  userId: string;
  mobile?: string;
  name?: string;
  message?: string;
}

export const authService = {
  demoLogin: (request: DemoLoginRequest) =>
    api.post<AuthResponse>('/auth/demo-login', request),
};
