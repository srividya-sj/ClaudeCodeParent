package com.demo.dashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A single row in the "Recent Transactions" table — a claim joined with its
 * policy holder for display.
 */
public record TransactionDto(
        String claimNumber,
        String policyNumber,
        String holderName,
        String category,
        String status,
        BigDecimal amount,
        BigDecimal paidAmount,
        LocalDate filedDate,
        String description
) {
}
