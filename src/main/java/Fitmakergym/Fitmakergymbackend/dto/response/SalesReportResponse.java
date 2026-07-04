package Fitmakergym.Fitmakergymbackend.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesReportResponse {

    private String month;
    private Double revenue;
    private Long members;
}