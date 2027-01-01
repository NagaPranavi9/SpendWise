/**
 * API configuration.
 * Web: localhost works when Expo web and Spring Boot run on the same machine.
 * Android emulator: use http://10.0.2.2:8080/api/v1
 * Physical phone: replace with your computer's LAN IP.
 */
const configuredBaseUrl =
  typeof process !== 'undefined' && process.env?.EXPO_PUBLIC_API_BASE_URL
    ? process.env.EXPO_PUBLIC_API_BASE_URL
    : 'http://localhost:8080/api/v1';

export const API_BASE_URL = configuredBaseUrl.replace(/\/+$/, '');
export const API_TIMEOUT_MS = 15000;
