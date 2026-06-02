package com.demo.dashboard.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * An insurance policy held by a customer. Kept as a plain immutable record since
 * the data lives entirely in memory for this prototype.
 */
public record Policy(
        Long id,
        String policyNumber,
        String holderName,
        ClaimCategory category,
        String status,          // ACTIVE / LAPSED / EXPIRED
        BigDecimal premium,     // annual premium
        BigDecimal coverageAmount,
        LocalDate startDate,
        LocalDate endDate
) {
}
