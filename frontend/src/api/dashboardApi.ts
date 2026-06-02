import axios from 'axios';
import type {
  BudgetVsActual,
  CategoryAnalysis,
  PolicyOverview,
  Transaction,
} from '../types/dashboard';

// Calls go to /api/* which the Vite dev server proxies to the Spring Boot backend.
const api = axios.create({
  baseURL: '/api',
});

export async function fetchOverview(): Promise<PolicyOverview> {
  const { data } = await api.get<PolicyOverview>('/overview');
  return data;
}

export async function fetchCategoryAnalysis(): Promise<CategoryAnalysis[]> {
  const { data } = await api.get<CategoryAnalysis[]>('/analysis/by-category');
  return data;
}

export async function fetchRecentTransactions(limit = 10): Promise<Transaction[]> {
  const { data } = await api.get<Transaction[]>('/transactions/recent', {
    params: { limit },
  });
  return data;
}

export async function fetchBudgetVsActual(): Promise<BudgetVsActual[]> {
  const { data } = await api.get<BudgetVsActual[]>('/budget-vs-actual');
  return data;
}
