interface ErrorStateProps {
  message?: string;
}

export default function ErrorState({
  message = 'Could not load data. Is the backend running on port 8080?',
}: ErrorStateProps) {
  return (
    <div className="flex h-40 flex-col items-center justify-center gap-2 rounded-lg bg-rose-50 px-4 text-center text-rose-600">
      <span className="text-2xl">⚠️</span>
      <span className="text-sm">{message}</span>
    </div>
  );
}
