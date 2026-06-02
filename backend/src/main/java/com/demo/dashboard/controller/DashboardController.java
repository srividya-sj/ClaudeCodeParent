package com.demo.dashboard.controller;

import com.demo.dashboard.dto.BudgetVsActualDto;
import com.demo.dashboard.dto.CategoryAnalysisDto;
import com.demo.dashboard.dto.PolicyOverviewDto;
import com.demo.dashboard.dto.TransactionDto;
import com.demo.dashboard.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST endpoints backing the policy overview dashboard widgets.
 */
@RestController
@RequestMapping("/api")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/overview")
    public PolicyOverviewDto getOverview() {
        return service.getOverview();
    }

    @GetMapping("/analysis/by-category")
    public List<CategoryAnalysisDto> getAnalysisByCategory() {
        return service.getAnalysisByCategory();
    }

    @GetMapping("/transactions/recent")
    public List<TransactionDto> getRecentTransactions(
            @RequestParam(name = "limit", defaultValue = "10") int limit) {
        return service.getRecentTransactions(limit);
    }

    @GetMapping("/budget-vs-actual")
    public List<BudgetVsActualDto> getBudgetVsActual() {
        return service.getBudgetVsActual();
    }
}
