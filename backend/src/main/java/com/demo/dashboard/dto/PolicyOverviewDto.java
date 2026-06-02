package com.demo.dashboard.dto;

import java.math.BigDecimal;

/**
 * Top-level KPI summary for the policy overview cards.
 */
public record PolicyOverviewDto(
        long totalPolicies,
        long activePolicies,
        BigDecimal totalPremium,
        long totalClaims,
        long openClaims,
        BigDecimal totalClaimAmount,
        BigDecimal totalPaidAmount,
        BigDecimal claimsRatio   // totalPaidAmount / totalPremium
) {
}
