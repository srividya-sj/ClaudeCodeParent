package com.demo.dashboard.service;

import com.demo.dashboard.dto.BudgetVsActualDto;
import com.demo.dashboard.dto.CategoryAnalysisDto;
import com.demo.dashboard.dto.PolicyOverviewDto;
import com.demo.dashboard.dto.TransactionDto;
import com.demo.dashboard.model.Claim;
import com.demo.dashboard.model.ClaimCategory;
import com.demo.dashboard.model.ClaimStatus;
import com.demo.dashboard.model.Policy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Computes all dashboard aggregations from the in-memory {@link MockDataStore}.
 */
@Service
public class DashboardService {

    /** Claims in these states are considered "open" (not yet settled or rejected). */
    private static final Set<ClaimStatus> OPEN_STATUSES =
            EnumSet.of(ClaimStatus.OPEN, ClaimStatus.IN_REVIEW, ClaimStatus.APPROVED);

    private final MockDataStore store;

    public DashboardService(MockDataStore store) {
        this.store = store;
    }

    public PolicyOverviewDto getOverview() {
        List<Policy> policies = store.getPolicies();
        List<Claim> claims = store.getClaims();

        long activePolicies = policies.stream()
                .filter(p -> "ACTIVE".equalsIgnoreCase(p.status()))
                .count();

        BigDecimal totalPremium = policies.stream()
                .map(Policy::premium)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long openClaims = claims.stream()
                .filter(c -> OPEN_STATUSES.contains(c.status()))
                .count();

        BigDecimal totalClaimAmount = claims.stream()
                .map(Claim::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalPaidAmount = claims.stream()
                .map(Claim::paidAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal claimsRatio = totalPremium.signum() == 0
                ? BigDecimal.ZERO
                : totalPaidAmount.divide(totalPremium, 2, RoundingMode.HALF_UP);

        return new PolicyOverviewDto(
                policies.size(),
                activePolicies,
                totalPremium,
                claims.size(),
                openClaims,
                totalClaimAmount,
                totalPaidAmount,
                claimsRatio
        );
    }

    public List<CategoryAnalysisDto> getAnalysisByCategory() {
        Map<ClaimCategory, List<Claim>> byCategory = store.getClaims().stream()
                .collect(Collectors.groupingBy(Claim::category));

        // Iterate the enum so every category appears in a stable order, even with zero claims.
        return java.util.Arrays.stream(ClaimCategory.values())
                .map(category -> {
                    List<Claim> categoryClaims = byCategory.getOrDefault(category, List.of());
                    BigDecimal total = categoryClaims.stream()
                            .map(Claim::amount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    return new CategoryAnalysisDto(category.name(), categoryClaims.size(), total);
                })
                .toList();
    }

    public List<TransactionDto> getRecentTransactions(int limit) {
        Map<Long, Policy> policiesById = store.getPolicies().stream()
                .collect(Collectors.toMap(Policy::id, Function.identity()));

        return store.getClaims().stream()
                .sorted(Comparator.comparing(Claim::filedDate).reversed())
                .limit(Math.max(0, limit))
                .map(claim -> {
                    Policy policy = policiesById.get(claim.policyId());
                    return new TransactionDto(
                            claim.claimNumber(),
                            policy != null ? policy.policyNumber() : "—",
                            policy != null ? policy.holderName() : "Unknown",
                            claim.category().name(),
                            claim.status().name(),
                            claim.amount(),
                            claim.paidAmount(),
                            claim.filedDate(),
                            claim.description()
                    );
                })
                .toList();
    }

    public List<BudgetVsActualDto> getBudgetVsActual() {
        // Actual = sum of paid amounts per category.
        Map<ClaimCategory, BigDecimal> actualByCategory = store.getClaims().stream()
                .collect(Collectors.groupingBy(
                        Claim::category,
                        Collectors.reducing(BigDecimal.ZERO, Claim::paidAmount, BigDecimal::add)));

        Map<ClaimCategory, BigDecimal> budgets = store.getCategoryBudgets();

        return java.util.Arrays.stream(ClaimCategory.values())
                .map(category -> new BudgetVsActualDto(
                        category.name(),
                        budgets.getOrDefault(category, BigDecimal.ZERO),
                        actualByCategory.getOrDefault(category, BigDecimal.ZERO)))
                .toList();
    }
}
