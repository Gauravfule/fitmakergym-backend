package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.entity.Plan;
import Fitmakergym.Fitmakergymbackend.repository.PlanRepository;
import Fitmakergym.Fitmakergymbackend.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    @Override
    public Plan createPlan(Plan plan) {
        return planRepository.save(plan);
    }

    @Override
    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    @Override
    public List<Plan> getPlansByBillingType(String billingType) {
        return planRepository.findByBillingType(billingType);
    }

    @Override
    public Plan updatePlan(Long id, Plan plan) {

        Plan existing = planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        existing.setName(plan.getName());
        existing.setDescription(plan.getDescription());
        existing.setPrice(plan.getPrice());
        existing.setBillingType(plan.getBillingType());
        existing.setHighlight(plan.isHighlight());

        return planRepository.save(existing);
    }

    @Override
    public void deletePlan(Long id) {
        planRepository.deleteById(id);
    }
    @Override
    public List<Plan> searchPlans(String name) {
        return planRepository.findByNameContainingIgnoreCase(name);
    }
}