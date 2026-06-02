import { useQuery } from '@tanstack/react-query';
import { fetchBudgetVsActual } from '../api/dashboardApi';

export function useBudgetVsActual() {
  return useQuery({
    queryKey: ['budget-vs-actual'],
    queryFn: fetchBudgetVsActual,
  });
}
