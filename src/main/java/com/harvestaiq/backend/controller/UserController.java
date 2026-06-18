package com.harvestaiq.backend.controller;

import com.harvestaiq.backend.dto.UserInputDTO;
import com.harvestaiq.backend.dto.UserLoginDTO;
import com.harvestaiq.backend.dto.UserOutputDTO;
import com.harvestaiq.backend.enums.Gender;
import com.harvestaiq.backend.enums.UserRole;
import com.harvestaiq.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestBody UserLoginDTO loginDTO) {

        try {
            UserOutputDTO user =
                    userService.loginUser(loginDTO);

            return ResponseEntity.ok(user);

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
    }

    @PostMapping("/add")
    public ResponseEntity<UserOutputDTO> createUser(

            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("password") String password,
            @RequestParam("userImage") MultipartFile userImage,
            @RequestParam("gender") String gender,
            @RequestParam("nicNumber") String nicNumber,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("email") String email,
            @RequestParam("active") Boolean active,
            @RequestParam("role") String role

    ) {

        try {

            String imagePath =
                    saveImage(userImage);

            UserInputDTO dto =
                    new UserInputDTO(
                            firstName,
                            lastName,
                            password,
                            imagePath,
                            nicNumber,
                            contactNumber,
                            email,
                            active,
                            Gender.valueOf(gender),
                            UserRole.valueOf(role)
                    );

            UserOutputDTO outputDTO =
                    userService.createUser(dto);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(outputDTO);

        }
//        catch (Exception e) {
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(UserOutputDTO.error(
//                            "Internal server error"));
//        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(UserOutputDTO.error(e.getMessage()));
        }

        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(UserOutputDTO.error("Internal server error"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserOutputDTO> updateUser(
            @PathVariable String id,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("password") String password,
            @RequestParam("userImage") MultipartFile userImage,
            @RequestParam("gender") String gender,
            @RequestParam("nicNumber") String nicNumber,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("email") String email,
            @RequestParam("active") Boolean active,
            @RequestParam("role") String role
    ) {
        try {
            String imagePath = saveImage(userImage);

            UserInputDTO dto = new UserInputDTO(
                    firstName,
                    lastName,
                    password,
                    imagePath,
                    nicNumber,
                    contactNumber,
                    email,
                    active,
                    com.harvestaiq.backend.enums.Gender.valueOf(gender),
                    com.harvestaiq.backend.enums.UserRole.valueOf(role)
            );

            UserOutputDTO outputDTO = userService.updateUser(id, dto);
            return ResponseEntity.ok(outputDTO);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(UserOutputDTO.error("Internal server error during update"));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserOutputDTO> getUser(
            @PathVariable String id) {

        return ResponseEntity.ok(
                userService.getUserById(id));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<UserOutputDTO>>
    getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully");
    }

    private String saveImage(
            MultipartFile image)
            throws IOException {

        String uploadDir =
                "uploads/users/user_";

        java.nio.file.Path path =
                Paths.get(uploadDir);

        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }

        String imageName =
                image.getOriginalFilename();

        String extension =
                imageName.substring(
                        imageName.lastIndexOf("."));

        String shortName =
                UUID.randomUUID() + extension;

        java.nio.file.Path filePath =
                Paths.get(uploadDir + shortName);

        Files.copy(
                image.getInputStream(),
                filePath);

        return filePath.toString();
    }
}