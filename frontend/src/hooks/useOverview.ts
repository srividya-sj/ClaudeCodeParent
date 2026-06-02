import { useQuery } from '@tanstack/react-query';
import { fetchOverview } from '../api/dashboardApi';

export function useOverview() {
  return useQuery({
    queryKey: ['overview'],
    queryFn: fetchOverview,
  });
}
