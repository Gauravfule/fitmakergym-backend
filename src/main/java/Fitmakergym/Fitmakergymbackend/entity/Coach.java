package Fitmakergym.Fitmakergymbackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Coach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String phone;

    private String specialization;

    private int experience;

    private double rating;


    private String imageUrl;

    @Column(length = 2000)
    private String bio;
}