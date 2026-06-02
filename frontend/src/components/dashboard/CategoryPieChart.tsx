import {
  Cell,
  Legend,
  Pie,
  PieChart,
  ResponsiveContainer,
  Tooltip,
} from 'recharts';
import { useCategoryAnalysis } from '../../hooks/useCategoryAnalysis';
import { useTheme } from '../../theme/ThemeProvider';
import { formatCurrency } from '../../utils/format';
import Card from '../common/Card';
import Loader from '../common/Loader';
import ErrorState from '../common/ErrorState';

// Same palette as the bar chart so a category keeps its colour across both views.
const COLORS = ['#3b82f6', '#10b981', '#f59e0b', '#8b5cf6', '#ef4444'];

export default function CategoryPieChart() {
  const { data, isLoading, isError } = useCategoryAnalysis();
  const { isDark } = useTheme();
  const legendColor = isDark ? '#94a3b8' : '#64748b';

  return (
    <Card title="Category Distribution" subtitle="Share of total claimed amount per line of business">
      {isLoading ? (
        <Loader label="Loading chart…" />
      ) : isError || !data ? (
        <ErrorState />
      ) : (
        <ResponsiveContainer width="100%" height={300}>
          <PieChart>
            <Pie
              data={data}
              dataKey="totalAmount"
              nameKey="category"
              cx="50%"
              cy="50%"
              outerRadius={100}
              innerRadius={50}
              paddingAngle={2}
            >
              {data.map((_, index) => (
                <Cell key={index} fill={COLORS[index % COLORS.length]} />
              ))}
            </Pie>
            <Tooltip formatter={(value: number) => [formatCurrency(value), 'Claimed']} />
            <Legend wrapperStyle={{ color: legendColor }} />
          </PieChart>
        </ResponsiveContainer>
      )}
    </Card>
  );
}
