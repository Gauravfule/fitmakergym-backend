package Fitmakergym.Fitmakergymbackend.entity;

import Fitmakergym.Fitmakergymbackend.entity.Plan;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlanFeature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String feature;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;
}