package com.dlsoftware.msvc.users_msvc.service.impl;

import com.dlsoftware.msvc.users_msvc.entities.RoleEntity;
import com.dlsoftware.msvc.users_msvc.entities.UserEntity;
import com.dlsoftware.msvc.users_msvc.repository.RoleRepository;
import com.dlsoftware.msvc.users_msvc.repository.UserRepository;
import com.dlsoftware.msvc.users_msvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true) // por defecto todos los métodos son de solo lectura
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username));
    }

    @Override
    public Optional<UserEntity> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<UserEntity> findAll() {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public UserEntity save(UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(getUserRoles(user));
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public UserEntity update(UserEntity user, Long id) {
        return userRepository.findById(id)
                .map(userDb -> {
                    userDb.setEmail(user.getEmail());
                    userDb.setUsername(user.getUsername());
                    if (user.getEnabled() != null) {
                        userDb.setEnabled(user.getEnabled());
                    }
                    userDb.setRoles(getUserRoles(user));
                    return userRepository.save(userDb);
                })
                .orElse(null);
    }


    @Override
    @Transactional
    public void delete(UserEntity user) {
        userRepository.delete(user);
    }

    private List<RoleEntity> getUserRoles(UserEntity user){
        List<RoleEntity> roles = new ArrayList<>();
        Optional<RoleEntity> roleOpt = roleRepository.findByName("ROLE_USER");
        roleOpt.ifPresent(roles::add);
        if (user.getIsAdmin() != null && user.getIsAdmin()) {
            Optional<RoleEntity> adminRoleOpt = roleRepository.findByName("ROLE_ADMIN");
            adminRoleOpt.ifPresent(roles::add);
        }
        return roles;
    }
}