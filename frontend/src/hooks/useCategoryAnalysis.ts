import { useQuery } from '@tanstack/react-query';
import { fetchCategoryAnalysis } from '../api/dashboardApi';

export function useCategoryAnalysis() {
  return useQuery({
    queryKey: ['category-analysis'],
    queryFn: fetchCategoryAnalysis,
  });
}
