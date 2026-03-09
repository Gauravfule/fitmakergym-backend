package Fitmakergym.Fitmakergymbackend.repository;

import Fitmakergym.Fitmakergymbackend.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Long> {

    List<Plan> findByBillingType(String billingType);
    List<Plan> findByNameContainingIgnoreCase(String name);

}