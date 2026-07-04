package Fitmakergym.Fitmakergymbackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MonthlyRevenueResponse {

    private String month;
    private Double amount;
}