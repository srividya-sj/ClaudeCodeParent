import { useRecentTransactions } from '../../hooks/useRecentTransactions';
import type { ClaimStatus } from '../../types/dashboard';
import { formatCurrency, formatDate } from '../../utils/format';
import Card from '../common/Card';
import Loader from '../common/Loader';
import ErrorState from '../common/ErrorState';

const statusStyles: Record<ClaimStatus, string> = {
  OPEN: 'bg-blue-100 text-blue-700',
  IN_REVIEW: 'bg-amber-100 text-amber-700',
  APPROVED: 'bg-indigo-100 text-indigo-700',
  PAID: 'bg-emerald-100 text-emerald-700',
  DENIED: 'bg-rose-100 text-rose-700',
};

function StatusBadge({ status }: { status: ClaimStatus }) {
  return (
    <span
      className={`inline-block rounded-full px-2.5 py-0.5 text-xs font-medium ${statusStyles[status]}`}
    >
      {status.replace('_', ' ')}
    </span>
  );
}

export default function RecentTransactions() {
  const { data, isLoading, isError } = useRecentTransactions(10);

  return (
    <Card title="Recent Transactions" subtitle="Latest claims filed across all policies">
      {isLoading ? (
        <Loader label="Loading transactions…" />
      ) : isError || !data ? (
        <ErrorState />
      ) : (
        <div className="overflow-x-auto">
          <table className="w-full text-left text-sm">
            <thead>
              <tr className="border-b border-slate-200 text-xs uppercase tracking-wide text-slate-500 dark:border-slate-700 dark:text-slate-400">
                <th className="px-3 py-2 font-medium">Claim</th>
                <th className="px-3 py-2 font-medium">Holder</th>
                <th className="px-3 py-2 font-medium">Category</th>
                <th className="px-3 py-2 font-medium">Filed</th>
                <th className="px-3 py-2 text-right font-medium">Amount</th>
                <th className="px-3 py-2 font-medium">Status</th>
              </tr>
            </thead>
            <tbody>
              {data.map((tx) => (
                <tr
                  key={tx.claimNumber}
                  className="border-b border-slate-100 hover:bg-slate-50 dark:border-slate-700/60 dark:hover:bg-slate-700/40"
                >
                  <td className="px-3 py-2.5">
                    <div className="font-medium text-slate-800 dark:text-slate-100">{tx.claimNumber}</div>
                    <div className="text-xs text-slate-400 dark:text-slate-500">{tx.policyNumber}</div>
                  </td>
                  <td className="px-3 py-2.5 text-slate-700 dark:text-slate-200">{tx.holderName}</td>
                  <td className="px-3 py-2.5 text-slate-600 dark:text-slate-300">{tx.category}</td>
                  <td className="px-3 py-2.5 text-slate-600 dark:text-slate-300">{formatDate(tx.filedDate)}</td>
                  <td className="px-3 py-2.5 text-right font-medium text-slate-800 dark:text-slate-100">
                    {formatCurrency(tx.amount)}
                  </td>
                  <td className="px-3 py-2.5">
                    <StatusBadge status={tx.status} />
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </Card>
  );
}
