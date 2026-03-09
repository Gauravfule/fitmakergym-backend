package Fitmakergym.Fitmakergymbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DietResponse {
    private String bmiCategory;
    private String dietPlan;
}
