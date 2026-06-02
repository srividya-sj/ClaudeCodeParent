package com.demo.dashboard.dto;

import java.math.BigDecimal;

/**
 * Claim totals for a single category, driving the "Analysis by Category" bar chart.
 */
public record CategoryAnalysisDto(
        String category,
        long claimCount,
        BigDecimal totalAmount
) {
}
