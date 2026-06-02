package com.demo.dashboard.service;

import com.demo.dashboard.model.Claim;
import com.demo.dashboard.model.ClaimCategory;
import com.demo.dashboard.model.ClaimStatus;
import com.demo.dashboard.model.Policy;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Holds the in-memory sample data set for the dashboard. Seeded once on startup.
 * No database is used for this Day-1 prototype.
 */
@Component
public class MockDataStore {

    private final List<Policy> policies = new ArrayList<>();
    private final List<Claim> claims = new ArrayList<>();
    private final Map<ClaimCategory, BigDecimal> categoryBudgets = new EnumMap<>(ClaimCategory.class);

    @PostConstruct
    void seed() {
        LocalDate today = LocalDate.now();

        // ---- Policies ----
        policies.add(new Policy(1L, "POL-10001", "Aisha Khan", ClaimCategory.AUTO, "ACTIVE",
                bd(1200), bd(35000), today.minusMonths(8), today.plusMonths(4)));
        policies.add(new Policy(2L, "POL-10002", "Brian O'Connor", ClaimCategory.AUTO, "ACTIVE",
                bd(1500), bd(42000), today.minusMonths(5), today.plusMonths(7)));
        policies.add(new Policy(3L, "POL-10003", "Chen Wei", ClaimCategory.HOME, "ACTIVE",
                bd(2400), bd(280000), today.minusMonths(11), today.plusMonths(1)));
        policies.add(new Policy(4L, "POL-10004", "Diana Prince", ClaimCategory.HOME, "LAPSED",
                bd(2100), bd(210000), today.minusMonths(14), today.minusMonths(2)));
        policies.add(new Policy(5L, "POL-10005", "Ethan Hunt", ClaimCategory.HEALTH, "ACTIVE",
                bd(3600), bd(150000), today.minusMonths(6), today.plusMonths(6)));
        policies.add(new Policy(6L, "POL-10006", "Fatima Noor", ClaimCategory.HEALTH, "ACTIVE",
                bd(4200), bd(200000), today.minusMonths(3), today.plusMonths(9)));
        policies.add(new Policy(7L, "POL-10007", "George Miller", ClaimCategory.LIFE, "ACTIVE",
                bd(5000), bd(500000), today.minusMonths(20), today.plusMonths(40)));
        policies.add(new Policy(8L, "POL-10008", "Hina Patel", ClaimCategory.LIFE, "ACTIVE",
                bd(4600), bd(450000), today.minusMonths(9), today.plusMonths(50)));
        policies.add(new Policy(9L, "POL-10009", "Igor Petrov", ClaimCategory.TRAVEL, "EXPIRED",
                bd(300), bd(15000), today.minusMonths(13), today.minusMonths(1)));
        policies.add(new Policy(10L, "POL-10010", "Julia Santos", ClaimCategory.TRAVEL, "ACTIVE",
                bd(450), bd(20000), today.minusMonths(2), today.plusMonths(1)));
        policies.add(new Policy(11L, "POL-10011", "Kenji Tanaka", ClaimCategory.AUTO, "ACTIVE",
                bd(1350), bd(38000), today.minusMonths(4), today.plusMonths(8)));
        policies.add(new Policy(12L, "POL-10012", "Lena Schmidt", ClaimCategory.HOME, "ACTIVE",
                bd(2250), bd(260000), today.minusMonths(7), today.plusMonths(5)));

        // ---- Claims ----
        int id = 5000;
        claims.add(new Claim((long) ++id, "CLM-" + id, 1L, ClaimCategory.AUTO, ClaimStatus.PAID,
                bd(4200), bd(4200), today.minusDays(3), "Rear-end collision, bumper and sensor repair"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 2L, ClaimCategory.AUTO, ClaimStatus.IN_REVIEW,
                bd(8800), bd(0), today.minusDays(1), "Hail damage to roof and windscreen"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 2L, ClaimCategory.AUTO, ClaimStatus.PAID,
                bd(1500), bd(1500), today.minusDays(40), "Windshield crack replacement"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 11L, ClaimCategory.AUTO, ClaimStatus.APPROVED,
                bd(3200), bd(0), today.minusDays(6), "Side mirror and door panel"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 11L, ClaimCategory.AUTO, ClaimStatus.DENIED,
                bd(2600), bd(0), today.minusDays(25), "Pre-existing damage, not covered"));

        claims.add(new Claim((long) ++id, "CLM-" + id, 3L, ClaimCategory.HOME, ClaimStatus.PAID,
                bd(15000), bd(15000), today.minusDays(8), "Kitchen fire restoration"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 3L, ClaimCategory.HOME, ClaimStatus.OPEN,
                bd(6500), bd(0), today.minusDays(2), "Basement flooding, water damage"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 4L, ClaimCategory.HOME, ClaimStatus.PAID,
                bd(9200), bd(9200), today.minusDays(55), "Storm roof damage"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 12L, ClaimCategory.HOME, ClaimStatus.IN_REVIEW,
                bd(11800), bd(0), today.minusDays(4), "Burst pipe, flooring replacement"));

        claims.add(new Claim((long) ++id, "CLM-" + id, 5L, ClaimCategory.HEALTH, ClaimStatus.PAID,
                bd(22000), bd(22000), today.minusDays(12), "Inpatient surgery and recovery"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 5L, ClaimCategory.HEALTH, ClaimStatus.PAID,
                bd(3400), bd(3400), today.minusDays(30), "Emergency room visit"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 6L, ClaimCategory.HEALTH, ClaimStatus.OPEN,
                bd(18500), bd(0), today.minusDays(1), "Scheduled cardiac procedure"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 6L, ClaimCategory.HEALTH, ClaimStatus.APPROVED,
                bd(7600), bd(0), today.minusDays(5), "MRI and specialist consultation"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 6L, ClaimCategory.HEALTH, ClaimStatus.PAID,
                bd(2100), bd(2100), today.minusDays(48), "Physiotherapy sessions"));

        claims.add(new Claim((long) ++id, "CLM-" + id, 7L, ClaimCategory.LIFE, ClaimStatus.IN_REVIEW,
                bd(120000), bd(0), today.minusDays(7), "Death benefit claim under review"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 8L, ClaimCategory.LIFE, ClaimStatus.PAID,
                bd(85000), bd(85000), today.minusDays(60), "Critical illness payout"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 8L, ClaimCategory.LIFE, ClaimStatus.OPEN,
                bd(40000), bd(0), today.minusDays(9), "Partial disability claim"));

        claims.add(new Claim((long) ++id, "CLM-" + id, 9L, ClaimCategory.TRAVEL, ClaimStatus.PAID,
                bd(1800), bd(1800), today.minusDays(20), "Trip cancellation, illness"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 9L, ClaimCategory.TRAVEL, ClaimStatus.DENIED,
                bd(900), bd(0), today.minusDays(35), "Lost luggage, insufficient documentation"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 10L, ClaimCategory.TRAVEL, ClaimStatus.PAID,
                bd(2300), bd(2300), today.minusDays(11), "Medical evacuation abroad"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 10L, ClaimCategory.TRAVEL, ClaimStatus.APPROVED,
                bd(650), bd(0), today.minusDays(3), "Delayed flight compensation"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 10L, ClaimCategory.TRAVEL, ClaimStatus.OPEN,
                bd(1200), bd(0), today.minusDays(2), "Emergency dental treatment overseas"));

        claims.add(new Claim((long) ++id, "CLM-" + id, 1L, ClaimCategory.AUTO, ClaimStatus.PAID,
                bd(2750), bd(2750), today.minusDays(15), "Tyre and alloy damage from pothole"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 12L, ClaimCategory.HOME, ClaimStatus.APPROVED,
                bd(5400), bd(0), today.minusDays(10), "Theft of household contents"));
        claims.add(new Claim((long) ++id, "CLM-" + id, 5L, ClaimCategory.HEALTH, ClaimStatus.IN_REVIEW,
                bd(9900), bd(0), today.minusDays(2), "Outpatient procedure pending review"));

        // ---- Per-category annual budget (expected payouts) for Budget vs Actual ----
        categoryBudgets.put(ClaimCategory.AUTO, bd(12000));
        categoryBudgets.put(ClaimCategory.HOME, bd(40000));
        categoryBudgets.put(ClaimCategory.HEALTH, bd(50000));
        categoryBudgets.put(ClaimCategory.LIFE, bd(150000));
        categoryBudgets.put(ClaimCategory.TRAVEL, bd(7000));
    }

    public List<Policy> getPolicies() {
        return Collections.unmodifiableList(policies);
    }

    public List<Claim> getClaims() {
        return Collections.unmodifiableList(claims);
    }

    public Map<ClaimCategory, BigDecimal> getCategoryBudgets() {
        return Collections.unmodifiableMap(categoryBudgets);
    }

    private static BigDecimal bd(double value) {
        return BigDecimal.valueOf(value);
    }
}
