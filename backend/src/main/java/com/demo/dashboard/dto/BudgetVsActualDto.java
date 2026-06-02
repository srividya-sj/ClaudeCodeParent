package com.demo.dashboard.dto;

import java.math.BigDecimal;

/**
 * Budgeted (expected) payout vs actual payout for a category, driving the
 * "Budget vs Actual" grouped bar chart.
 */
public record BudgetVsActualDto(
        String category,
        BigDecimal budget,
        BigDecimal actual
) {
}
