package com.dlsoftware.msvc.oauth_msvc.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class User {

    private Long id;
    private String username;
    private String password;
    private boolean enabled;
    private boolean admin;
    private List<Role> roles;
    private String email;
}
