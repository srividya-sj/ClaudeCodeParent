interface LoaderProps {
  label?: string;
}

export default function Loader({ label = 'Loading…' }: LoaderProps) {
  return (
    <div className="flex h-40 flex-col items-center justify-center gap-3 text-slate-400">
      <span className="h-8 w-8 animate-spin rounded-full border-2 border-slate-300 border-t-brand-light" />
      <span className="text-sm">{label}</span>
    </div>
  );
}
