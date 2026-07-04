package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.entity.Plan;
import Fitmakergym.Fitmakergymbackend.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8080")
public class PlanController {

    private final PlanService planService;

    // Create Plan (Admin)
    @PostMapping
    public Plan createPlan(@RequestBody Plan plan) {
        return planService.createPlan(plan);
    }

    // Get All Plans
    @GetMapping
    public List<Plan> getAllPlans() {
        return planService.getAllPlans();
    }

    // Get Plans by Billing Type
    @GetMapping("/billing")
    public List<Plan> getPlansByBillingType(@RequestParam String type) {
        return planService.getPlansByBillingType(type);
    }

    // Update Plan
    @PutMapping("/{id}")
    public Plan updatePlan(@PathVariable Long id,
                           @RequestBody Plan plan) {
        return planService.updatePlan(id, plan);
    }

    // Delete Plan
    @DeleteMapping("/{id}")
    public String deletePlan(@PathVariable Long id) {
        planService.deletePlan(id);
        return "Plan deleted successfully";
    }
    @GetMapping("/search")
    public List<Plan> searchPlans(@RequestParam String name) {
        return planService.searchPlans(name);
    }

}