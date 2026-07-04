package Fitmakergym.Fitmakergymbackend.dto.response;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class DashboardResponse {

    private long totalMembers;
    private long totalCoaches;
    private long totalEquipment;
    private double totalRevenue;

    private List<?> recentMembers;

    private Map<String, Long> planDistribution;

    private List<MonthlyRevenueResponse> monthlyRevenue;


}