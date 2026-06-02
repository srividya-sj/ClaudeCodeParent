import PolicyOverview from './PolicyOverview';
import CategoryAnalysisChart from './CategoryAnalysisChart';
import CategoryPieChart from './CategoryPieChart';
import BudgetVsActualChart from './BudgetVsActualChart';
import RecentTransactions from './RecentTransactions';

export default function Dashboard() {
  return (
    <div className="space-y-6">
      {/* KPI summary cards */}
      <PolicyOverview />

      {/* Charts row: bar chart with the matching pie chart stacked below it */}
      <div className="grid grid-cols-1 items-start gap-6 lg:grid-cols-2">
        <div className="space-y-6">
          <CategoryAnalysisChart />
          <CategoryPieChart />
        </div>
        <BudgetVsActualChart />
      </div>

      {/* Recent transactions table */}
      <RecentTransactions />
    </div>
  );
}
