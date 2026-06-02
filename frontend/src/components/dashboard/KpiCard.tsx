interface KpiCardProps {
  label: string;
  value: string;
  hint?: string;
  accent?: 'blue' | 'green' | 'amber' | 'rose' | 'slate';
}

const accentClasses: Record<NonNullable<KpiCardProps['accent']>, string> = {
  blue: 'border-l-blue-500',
  green: 'border-l-emerald-500',
  amber: 'border-l-amber-500',
  rose: 'border-l-rose-500',
  slate: 'border-l-slate-400',
};

export default function KpiCard({ label, value, hint, accent = 'blue' }: KpiCardProps) {
  return (
    <div
      className={`rounded-xl border-l-4 bg-white p-4 shadow-sm ring-1 ring-slate-200 dark:bg-slate-800 dark:ring-slate-700 ${accentClasses[accent]}`}
    >
      <p className="text-xs font-medium uppercase tracking-wide text-slate-500 dark:text-slate-400">
        {label}
      </p>
      <p className="mt-1 text-2xl font-semibold text-slate-800 dark:text-slate-100">{value}</p>
      {hint && <p className="mt-1 text-xs text-slate-400 dark:text-slate-500">{hint}</p>}
    </div>
  );
}
