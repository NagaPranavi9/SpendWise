import { api } from '../lib/api';
import type { Category } from '../types/api';

export const categoryService = {
  list: () => api.get<Category[]>('/categories'),
  create: (request: Omit<Category, 'id'>) => api.post<Category>('/categories', request),
  update: (id: string, request: Partial<Omit<Category, 'id'>>) =>
    api.put<Category>(`/categories/${encodeURIComponent(id)}`, request),
  remove: (id: string) => api.delete<void>(`/categories/${encodeURIComponent(id)}`),
};
