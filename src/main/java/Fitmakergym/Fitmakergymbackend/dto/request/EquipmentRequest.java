package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipmentRequest {

    private String name;
    private String category;
    private String quantity;
    private String purchaseDate;
    private String condition;

}