package com.dlsoftware.msvc.users_msvc.repository;

import com.dlsoftware.msvc.users_msvc.entities.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(String name);
}
