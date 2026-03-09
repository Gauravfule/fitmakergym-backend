package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MemberRequest {

    private String name;
    private String email;
    private String phone;
    private String membershipPlan;
    private LocalDate joiningDate;
    private String status;
}