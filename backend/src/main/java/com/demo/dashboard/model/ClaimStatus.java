package com.demo.dashboard.model;

/**
 * Lifecycle state of a claim. OPEN and IN_REVIEW are considered "open" claims;
 * PAID claims contribute to actual payouts.
 */
public enum ClaimStatus {
    OPEN,
    IN_REVIEW,
    APPROVED,
    PAID,
    DENIED
}
