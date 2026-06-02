import type { ReactNode } from 'react';
import Header from './Header';
import Footer from './Footer';

interface DashboardLayoutProps {
  children: ReactNode;
}

export default function DashboardLayout({ children }: DashboardLayoutProps) {
  return (
    <div className="flex min-h-screen flex-col bg-slate-100 dark:bg-slate-900">
      <Header />
      <main className="mx-auto w-full max-w-7xl flex-1 px-6 py-6">{children}</main>
      <Footer />
    </div>
  );
}
