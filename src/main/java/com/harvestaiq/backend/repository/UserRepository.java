package com.harvestaiq.backend.repository;

import com.harvestaiq.backend.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByNicNumber(String nicNumber);

    boolean existsByContactNumber(String contactNumber);
}