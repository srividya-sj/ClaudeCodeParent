import { useQuery } from '@tanstack/react-query';
import { fetchRecentTransactions } from '../api/dashboardApi';

export function useRecentTransactions(limit = 10) {
  return useQuery({
    queryKey: ['recent-transactions', limit],
    queryFn: () => fetchRecentTransactions(limit),
  });
}
