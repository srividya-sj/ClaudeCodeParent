// TypeScript interfaces mirroring the backend DTOs (com.demo.dashboard.dto).
// BigDecimal values are serialized as JSON numbers by Jackson.

export interface PolicyOverview {
  totalPolicies: number;
  activePolicies: number;
  totalPremium: number;
  totalClaims: number;
  openClaims: number;
  totalClaimAmount: number;
  totalPaidAmount: number;
  claimsRatio: number;
}

export interface CategoryAnalysis {
  category: string;
  claimCount: number;
  totalAmount: number;
}

export type ClaimStatus =
  | 'OPEN'
  | 'IN_REVIEW'
  | 'APPROVED'
  | 'PAID'
  | 'DENIED';

export interface Transaction {
  claimNumber: string;
  policyNumber: string;
  holderName: string;
  category: string;
  status: ClaimStatus;
  amount: number;
  paidAmount: number;
  filedDate: string; // ISO date (yyyy-MM-dd)
  description: string;
}

export interface BudgetVsActual {
  category: string;
  budget: number;
  actual: number;
}
