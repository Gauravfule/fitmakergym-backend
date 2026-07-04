package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.Data;

@Data
public class    CoachRequest {
    private String name;
    private String email;
    private String phone;
    private String specialization;
    private int experience;
    private double rating;
    private String imageUrl;
    private String bio;

}
