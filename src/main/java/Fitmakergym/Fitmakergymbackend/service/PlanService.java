package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.entity.Plan;

import java.util.List;

public interface PlanService {

    Plan createPlan(Plan plan);

    List<Plan> getAllPlans();

    List<Plan> getPlansByBillingType(String billingType);

    Plan updatePlan(Long id, Plan plan);

    void deletePlan(Long id);

    List<Plan> searchPlans(String name);
}