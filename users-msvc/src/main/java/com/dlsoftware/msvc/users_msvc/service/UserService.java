package com.dlsoftware.msvc.users_msvc.service;

import com.dlsoftware.msvc.users_msvc.entities.UserEntity;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Optional;

public interface UserService {

    Optional<UserEntity> findByUsername(@NotBlank String username);

    Optional<UserEntity> findById(Long id);

    List<UserEntity> findAll();

    UserEntity save(UserEntity user);

    UserEntity update(UserEntity user, Long id);

    void delete(UserEntity user);
}
