package com.dlsoftware.msvc.oauth_msvc.services;

import com.dlsoftware.msvc.oauth_msvc.models.User;
import io.micrometer.tracing.Tracer;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Slf4j
public class UserService implements UserDetailsService {

    private final WebClient webClient;

    private final Tracer tracer;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("Loading user by username in UserService OAUTH{}", username);

        Map<String, String> params = new HashMap<>();
        params.put("username", username);

        try {
            User user = webClient.get().uri("/username/{username}", params)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .bodyToMono(User.class)
                    .block();

            List<GrantedAuthority> roles = user.getRoles().stream()
                    .map(role -> new SimpleGrantedAuthority(role.getName()))
                    .collect(Collectors.toList());
            log.info("Loaded user by username {} correctly", username);
            tracer.currentSpan()
                    .tag("success.login.message", "User logged in "+ username);
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(), user.getPassword(), user.isEnabled(),
                    true, true, true,
                    roles
            );
        } catch (WebClientResponseException e) {
            tracer.currentSpan()
                    .tag("error.login.message", e.getMessage());
            log.error("Error loading user by username {}", e.getMessage());
            throw new UsernameNotFoundException(e.getMessage());
        }
    }

}
