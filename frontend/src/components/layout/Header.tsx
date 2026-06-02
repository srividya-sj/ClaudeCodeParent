import ThemeToggle from './ThemeToggle';

export default function Header() {
  return (
    <header className="bg-brand text-white shadow">
      <div className="mx-auto flex max-w-7xl items-center justify-between px-6 py-4">
        <div className="flex items-center gap-3">
          <span className="flex h-9 w-9 items-center justify-center rounded-lg bg-white/15 text-lg">
            🛡️
          </span>
          <div>
            <h1 className="text-lg font-semibold leading-tight">Policy Overview Dashboard</h1>
            <p className="text-xs text-blue-100">Insurance Claims Processing System</p>
          </div>
        </div>
        <div className="flex items-center gap-4">
          <span className="hidden text-sm text-blue-100 sm:block">Claims Operations</span>
          <ThemeToggle />
        </div>
      </div>
    </header>
  );
}
