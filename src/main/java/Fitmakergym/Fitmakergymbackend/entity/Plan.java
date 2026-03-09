package Fitmakergym.Fitmakergymbackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    // Plan name (PRO, CUSTOM, BEGINNER)
    private String name;

    // Plan description
    private String description;

    // Plan price
    private double price;

    // Monthly or Annually
    private String billingType;

    // Popular plan highlight
    private boolean highlight;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL)
    private List<PlanFeature> features;
}
