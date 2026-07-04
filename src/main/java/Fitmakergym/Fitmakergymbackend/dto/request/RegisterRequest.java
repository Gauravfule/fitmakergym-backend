package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String phoneNo;
    private String password;
    private String confirmPassword;
    private String profileImage;
}