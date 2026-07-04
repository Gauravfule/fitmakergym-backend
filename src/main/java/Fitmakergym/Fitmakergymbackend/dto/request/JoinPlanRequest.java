package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.Data;

@Data
public class JoinPlanRequest {

    private String email;
    private String planName;
}