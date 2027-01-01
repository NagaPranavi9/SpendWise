import { API_BASE_URL } from '../config/env';

export interface ImportResult {
  importedCount?: number;
  skippedCount?: number;
  message?: string;
}

/**
 * The backend CSV endpoint accepts text/csv. This intentionally sends the
 * original CSV text rather than JSON. Confirm the endpoint contract with the
 * backend module before using a production statement.
 */
export async function importCsv(csvText: string): Promise<ImportResult> {
  const response = await fetch(`${API_BASE_URL}/transactions/import/csv`, {
    method: 'POST',
    headers: { 'Content-Type': 'text/plain', Accept: 'application/json' },
    body: csvText,
  });

  const result = await response.json().catch(() => ({}));
  if (!response.ok) {
    throw new Error(result?.message || `CSV import failed (${response.status})`);
  }
  return result as ImportResult;
}
