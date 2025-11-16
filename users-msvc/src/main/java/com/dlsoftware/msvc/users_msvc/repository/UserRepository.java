package com.dlsoftware.msvc.users_msvc.repository;

import com.dlsoftware.msvc.users_msvc.entities.UserEntity;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(@NotBlank String username);
}
