package Fitmakergym.Fitmakergymbackend.dto.request;

import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileUpdateRequest {
    private String name;

    private String phoneNo;

    private String profileImage;

}
