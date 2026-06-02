package com.demo.dashboard.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A claim filed against a {@link Policy}. {@code amount} is the claimed value;
 * {@code paidAmount} is what has actually been paid out so far.
 */
public record Claim(
        Long id,
        String claimNumber,
        Long policyId,
        ClaimCategory category,
        ClaimStatus status,
        BigDecimal amount,
        BigDecimal paidAmount,
        LocalDate filedDate,
        String description
) {
}
