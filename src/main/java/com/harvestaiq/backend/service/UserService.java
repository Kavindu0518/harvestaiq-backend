package com.harvestaiq.backend.service;

import com.harvestaiq.backend.dto.UserInputDTO;
import com.harvestaiq.backend.dto.UserLoginDTO;
import com.harvestaiq.backend.dto.UserOutputDTO;

import java.util.List;

public interface UserService {

    UserOutputDTO loginUser(UserLoginDTO loginDTO);

    UserOutputDTO createUser(UserInputDTO dto);

    UserOutputDTO updateUser(String id, UserInputDTO dto);

    UserOutputDTO getUserById(String id);

    List<UserOutputDTO> getAllUsers();

    void deleteUser(String id);
}