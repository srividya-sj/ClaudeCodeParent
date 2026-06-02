import {
  Bar,
  BarChart,
  CartesianGrid,
  Legend,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis,
} from 'recharts';
import { useBudgetVsActual } from '../../hooks/useBudgetVsActual';
import { useTheme } from '../../theme/ThemeProvider';
import { formatCurrency, formatCurrencyCompact } from '../../utils/format';
import Card from '../common/Card';
import Loader from '../common/Loader';
import ErrorState from '../common/ErrorState';

export default function BudgetVsActualChart() {
  const { data, isLoading, isError } = useBudgetVsActual();
  const { isDark } = useTheme();
  const axisColor = isDark ? '#94a3b8' : '#64748b';
  const gridColor = isDark ? '#334155' : '#e2e8f0';

  return (
    <Card
      title="Budget vs Actual"
      subtitle="Budgeted payout vs actual paid, per category"
    >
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
              formatter={(value: number, name) => [formatCurrency(value), name]}
              cursor={{ fill: 'rgba(148, 163, 184, 0.1)' }}
            />
            <Legend wrapperStyle={{ color: axisColor }} />
            <Bar dataKey="budget" name="Budget" fill="#94a3b8" radius={[6, 6, 0, 0]} maxBarSize={36} />
            <Bar dataKey="actual" name="Actual" fill="#3b82f6" radius={[6, 6, 0, 0]} maxBarSize={36} />
          </BarChart>
        </ResponsiveContainer>
      )}
    </Card>
  );
}
