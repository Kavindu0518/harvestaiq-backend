package com.harvestaiq.backend.service.impl;

import com.harvestaiq.backend.dto.UserInputDTO;
import com.harvestaiq.backend.dto.UserLoginDTO;
import com.harvestaiq.backend.dto.UserOutputDTO;
import com.harvestaiq.backend.entity.User;
import com.harvestaiq.backend.repository.UserRepository;
import com.harvestaiq.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserOutputDTO loginUser(UserLoginDTO loginDTO) {

        User user = userRepository
                .findByEmailIgnoreCase(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                loginDTO.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        return UserOutputDTO.success(
                "Login successful",
                user
        );
    }

//    @Override
//    public UserOutputDTO createUser(UserInputDTO dto) {
//
//        if (userRepository.existsByEmailIgnoreCase(dto.getEmail())) {
//            throw new RuntimeException("User already exists");
//        }
//
//        User user = mapToEntity(dto);
//
//        return mapToOutputDTO(
//                userRepository.save(user)
//        );
//    }

    @Override
    public UserOutputDTO createUser(UserInputDTO dto) {

//        if (userRepository.existsByEmailIgnoreCase(dto.getEmail())) {
//            throw new RuntimeException("User already exists");
//        }

        if (userRepository.existsByEmailIgnoreCase(dto.getEmail())) {
            throw new RuntimeException("This email address is already registered.");
        }

        if (userRepository.existsByNicNumber(dto.getNicNumber())) {
            throw new RuntimeException("This NIC number is already registered.");
        }

        if (userRepository.existsByContactNumber(dto.getContactNumber())) {
            throw new RuntimeException("This contact number is already registered.");
        }

        User user = mapToEntity(dto);

        user.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        return mapToOutputDTO(
                userRepository.save(user)
        );
    }

//    @Override
//    public UserOutputDTO updateUser(String id, UserInputDTO dto) {
//
//        User existingUser = userRepository.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("User not found"));
//
//        existingUser.setFirstName(dto.getFirstName());
//        existingUser.setLastName(dto.getLastName());
//        existingUser.setPassword(dto.getPassword());
//        existingUser.setUserImage(dto.getUserImage());
//        existingUser.setGender(dto.getGender());
//        existingUser.setNicNumber(dto.getNicNumber());
//        existingUser.setContactNumber(dto.getContactNumber());
//        existingUser.setEmail(dto.getEmail());
//        existingUser.setActive(dto.getActive());
//        existingUser.setRole(dto.getRole());
//
//        return mapToOutputDTO(
//                userRepository.save(existingUser)
//        );
//    }

    @Override
    public UserOutputDTO updateUser(String id, UserInputDTO dto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        existingUser.setFirstName(dto.getFirstName());
        existingUser.setLastName(dto.getLastName());

        if(dto.getPassword() != null &&
                !dto.getPassword().isBlank()) {

            existingUser.setPassword(
                    passwordEncoder.encode(dto.getPassword())
            );
        }

        existingUser.setUserImage(dto.getUserImage());
        existingUser.setGender(dto.getGender());
        existingUser.setNicNumber(dto.getNicNumber());
        existingUser.setContactNumber(dto.getContactNumber());
        existingUser.setEmail(dto.getEmail());
        existingUser.setActive(dto.getActive());
        existingUser.setRole(dto.getRole());

        return mapToOutputDTO(
                userRepository.save(existingUser)
        );
    }

    @Override
    public UserOutputDTO getUserById(String id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return mapToOutputDTO(user);
    }

    @Override
    public List<UserOutputDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToOutputDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(String id) {

        userRepository.deleteById(id);
    }

    private User mapToEntity(UserInputDTO dto) {

        return User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .password(dto.getPassword())
                .userImage(dto.getUserImage())
                .gender(dto.getGender())
                .nicNumber(dto.getNicNumber())
                .contactNumber(dto.getContactNumber())
                .email(dto.getEmail())
                .active(dto.getActive())
                .role(dto.getRole())
                .build();
    }

    private UserOutputDTO mapToOutputDTO(User user) {

        return UserOutputDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .userImage(user.getUserImage())
                .gender(user.getGender())
                .nicNumber(user.getNicNumber())
                .contactNumber(user.getContactNumber())
                .email(user.getEmail())
                .active(user.getActive())
                .role(user.getRole())
                .build();
    }
}