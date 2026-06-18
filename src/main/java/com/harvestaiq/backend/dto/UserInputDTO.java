package com.harvestaiq.backend.dto;

import com.harvestaiq.backend.enums.Gender;
import com.harvestaiq.backend.enums.UserRole;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserInputDTO {

    private String firstName;

    private String lastName;

    private String password;

    private String userImage;

    private String nicNumber;

    private String contactNumber;

    private String email;

    private Boolean active;

    private Gender gender;

    private UserRole role;
}