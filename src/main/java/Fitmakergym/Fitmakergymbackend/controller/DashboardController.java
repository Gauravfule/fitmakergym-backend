package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.response.DashboardResponse;
import Fitmakergym.Fitmakergymbackend.service.DashboardService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8080")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse getDashboard() {

        return dashboardService
                .getDashboardData();
    }
}