//package com.harvestaiq.backend.dto;
//
//import com.harvestaiq.backend.entity.User;
//import com.harvestaiq.backend.enums.Gender;
//import com.harvestaiq.backend.enums.UserRole;
//import lombok.*;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class UserOutputDTO {
//
//    private String id;
//
//    private String firstName;
//
//    private String lastName;
//
//    private String userImage;
//
//    private String nicNumber;
//
//    private String contactNumber;
//
//    private String email;
//
//    private Boolean active;
//
//    private Gender gender;
//
//    private UserRole role;
//
//    private String message;
//
//    public static UserOutputDTO success(
//            String message,
//            User user
//    ) {
//        return UserOutputDTO.builder()
//                .id(user.getId())
//                .firstName(user.getFirstName())
//                .lastName(user.getLastName())
//                .userImage(user.getUserImage())
//                .nicNumber(user.getNicNumber())
//                .contactNumber(user.getContactNumber())
//                .email(user.getEmail())
//                .active(user.getActive())
//                .gender(user.getGender())
//                .role(user.getRole())
//                .message(message)
//                .build();
//    }
//
//    public static UserOutputDTO error(
//            String message
//    ) {
//        return UserOutputDTO.builder()
//                .message(message)
//                .build();
//    }
//}


package com.harvestaiq.backend.dto;

import com.harvestaiq.backend.entity.User;
import com.harvestaiq.backend.enums.Gender;
import com.harvestaiq.backend.enums.UserRole;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserOutputDTO {

    private String id;

    private String firstName;

    private String lastName;

    private String userImage;

    private String nicNumber;

    private String contactNumber;

    private String email;

    private Boolean active;

    private Gender gender;

    private UserRole role;

    private String token; // JWT Login response සඳහා

    private String message;

    public static UserOutputDTO success(String message, User user) {
        return UserOutputDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .userImage(user.getUserImage())
                .nicNumber(user.getNicNumber())
                .contactNumber(user.getContactNumber())
                .email(user.getEmail())
                .active(user.getActive())
                .gender(user.getGender())
                .role(user.getRole())
                .message(message)
                .build();
    }

    public static UserOutputDTO loginSuccess(
            String message,
            String token,
            User user
    ) {
        return UserOutputDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .userImage(user.getUserImage())
                .nicNumber(user.getNicNumber())
                .contactNumber(user.getContactNumber())
                .email(user.getEmail())
                .active(user.getActive())
                .gender(user.getGender())
                .role(user.getRole())
                .token(token)
                .message(message)
                .build();
    }

    public static UserOutputDTO error(String message) {
        return UserOutputDTO.builder()
                .message(message)
                .build();
    }
}