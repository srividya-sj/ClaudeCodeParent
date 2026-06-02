import {
  Bar,
  BarChart,
  CartesianGrid,
  Cell,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis,
} from 'recharts';
import { useCategoryAnalysis } from '../../hooks/useCategoryAnalysis';
import { useTheme } from '../../theme/ThemeProvider';
import { formatCurrency, formatCurrencyCompact } from '../../utils/format';
import Card from '../common/Card';
import Loader from '../common/Loader';
import ErrorState from '../common/ErrorState';

const COLORS = ['#3b82f6', '#10b981', '#f59e0b', '#8b5cf6', '#ef4444'];

export default function CategoryAnalysisChart() {
  const { data, isLoading, isError } = useCategoryAnalysis();
  const { isDark } = useTheme();
  const axisColor = isDark ? '#94a3b8' : '#64748b';
  const gridColor = isDark ? '#334155' : '#e2e8f0';

  return (
    <Card title="Analysis by Category" subtitle="Total claimed amount per line of business">
      {isLoading ? (
        <Loader label="Loading chart…" />
      ) : isError || !data ? (
        <ErrorState />
      ) : (
        <ResponsiveContainer width="100%" height={300}>
          <BarChart data={data} margin={{ top: 8, right: 8, left: 8, bottom: 0 }}>
            <CartesianGrid strokeDasharray="3 3" vertical={false} stroke={gridColor} />
            <XAxis
              dataKey="category"
              tickLine={false}
              axisLine={false}
              tick={{ fill: axisColor, fontSize: 12 }}
            />
            <YAxis
              tickFormatter={formatCurrencyCompact}
              tickLine={false}
              axisLine={false}
              tick={{ fill: axisColor, fontSize: 12 }}
            />
            <Tooltip
              formatter={(value: number) => [formatCurrency(value), 'Claimed']}
              cursor={{ fill: 'rgba(148, 163, 184, 0.1)' }}
            />
            <Bar dataKey="totalAmount" radius={[6, 6, 0, 0]} maxBarSize={64}>
              {data.map((_, index) => (
                <Cell key={index} fill={COLORS[index % COLORS.length]} />
              ))}
            </Bar>
          </BarChart>
        </ResponsiveContainer>
      )}
    </Card>
  );
}
