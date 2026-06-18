//package com.harvestaiq.backend.entity;
//
//import com.harvestaiq.backend.enums.Gender;
//import com.harvestaiq.backend.enums.UserRole;
//import lombok.*;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//@Document(collection = "users")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class User {
//
//    @Id
//    private String id;
//
//    private String firstName;
//
//    private String lastName;
//
//    private String password;
//
//    private String userImage;
//
//    private String nicNumber;
//
//    private String contactNumber;
//
//    private String email;
//
//    @Builder.Default
//    private Boolean active = true;
//
//    private Gender gender;
//
//    private UserRole role;
//
//    @PrePersist
//    @PreUpdate
//    public void encryptPassword() {
//        if (this.password != null &&
//                !this.password.startsWith("$2a$")) {
//
//            this.password =
//                    new BCryptPasswordEncoder()
//                            .encode(this.password);
//        }
//    }
//}



package com.harvestaiq.backend.entity;

import com.harvestaiq.backend.enums.Gender;
import com.harvestaiq.backend.enums.UserRole;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    private String firstName;

    private String lastName;

    private String password;

    private String userImage;

    private String nicNumber;

    private String contactNumber;

    private String email;

    @Builder.Default
    private Boolean active = true;

    private Gender gender;

    private UserRole role;
}