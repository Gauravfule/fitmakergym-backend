package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.response.SalesReportResponse;
import Fitmakergym.Fitmakergymbackend.entity.Revenue;
import Fitmakergym.Fitmakergymbackend.service.RevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/revenue")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class RevenueController {

    private final RevenueService revenueService;

    @PostMapping("/add")
    public ResponseEntity<Revenue> addRevenue(
            @RequestBody Revenue revenue
    ) {
        return ResponseEntity.ok(
                revenueService.saveRevenue(revenue)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<List<Revenue>> getRevenue() {
        return ResponseEntity.ok(
                revenueService.getAllRevenue()
        );
    }

    @GetMapping("/report")
    public ResponseEntity<List<SalesReportResponse>> getReport() {

        List<Revenue> revenues = revenueService.getAllRevenue();

        Map<String, List<Revenue>> grouped =
                revenues.stream()
                        .collect(Collectors.groupingBy(
                                r -> r.getPaymentDate().getMonth().toString()
                        ));

        List<SalesReportResponse> report = new ArrayList<>();

        grouped.forEach((month, revenueList) -> {

            double totalRevenue =
                    revenueList.stream()
                            .mapToDouble(Revenue::getAmount)
                            .sum();

            long members = revenueList.size();

            report.add(
                    new SalesReportResponse(
                            month,
                            totalRevenue,
                            members
                    )
            );
        });

        return ResponseEntity.ok(report);
    }
}