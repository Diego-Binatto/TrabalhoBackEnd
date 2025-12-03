package com.example.sghss.controller;

import com.example.sghss.dto.RelatorioDashboardDTO;
import com.example.sghss.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ResponseEntity<RelatorioDashboardDTO> dashboard() {
        return ResponseEntity.ok(dashboardService.obterDashboardHoje());
    }
}
