import { useOverview } from '../../hooks/useOverview';
import { formatCurrency, formatNumber } from '../../utils/format';
import KpiCard from './KpiCard';
import Loader from '../common/Loader';
import ErrorState from '../common/ErrorState';

export default function PolicyOverview() {
  const { data, isLoading, isError } = useOverview();

  if (isLoading) return <Loader label="Loading overview…" />;
  if (isError || !data) return <ErrorState />;

  return (
    <div className="grid grid-cols-2 gap-4 md:grid-cols-3 xl:grid-cols-6">
      <KpiCard
        label="Total Policies"
        value={formatNumber(data.totalPolicies)}
        hint={`${formatNumber(data.activePolicies)} active`}
        accent="blue"
      />
      <KpiCard
        label="Total Premium"
        value={formatCurrency(data.totalPremium)}
        hint="annual"
        accent="green"
      />
      <KpiCard
        label="Total Claims"
        value={formatNumber(data.totalClaims)}
        hint={`${formatNumber(data.openClaims)} open`}
        accent="amber"
      />
      <KpiCard
        label="Open Claims"
        value={formatNumber(data.openClaims)}
        hint="awaiting settlement"
        accent="rose"
      />
      <KpiCard
        label="Paid Out"
        value={formatCurrency(data.totalPaidAmount)}
        hint={`of ${formatCurrency(data.totalClaimAmount)} claimed`}
        accent="slate"
      />
      <KpiCard
        label="Claims Ratio"
        value={`${(data.claimsRatio * 100).toFixed(0)}%`}
        hint="paid ÷ premium"
        accent={data.claimsRatio > 1 ? 'rose' : 'green'}
      />
    </div>
  );
}
