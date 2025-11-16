package com.dlsoftware.msvc.gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.context.NoOpServerSecurityContextRepository;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.stream.Collectors;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityWebFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(
                auth -> {
                    auth
                        .requestMatchers("/authorized", "/logout").permitAll()
                        .requestMatchers(HttpMethod.GET, "api/items/all", "api/products/all", "api/users/").permitAll()
                        .requestMatchers(HttpMethod.GET,  "api/items/{id}", "api/products/{id}", "api/users/{id}").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/items/**", "/api/products/**", "/api/users/**").hasRole("ADMIN")
                        .anyRequest().authenticated();
                })
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .sessionManagement(
                        session ->
                            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)

                )
                .oauth2Login(
                        login -> login.loginPage(
                                "/oauth2/authorization/client-app"
                        )
                )
                .oauth2Client(withDefaults())
                .oauth2ResourceServer(
                oauth2 -> oauth2.jwt(
                        jwtSpec -> jwtSpec.jwtAuthenticationConverter(
                                (Converter<Jwt, AbstractAuthenticationToken>) source -> {

                                    // Obtenemos los roles y claims definidos del lado del auth server
                                    Collection<String> roles = source.getClaimAsStringList("roles"); // mismo nombre que pusimos en el claim
                                    Collection<GrantedAuthority> authorities = roles.stream()
                                            .map(SimpleGrantedAuthority::new)
                                            .collect(Collectors.toList());

                                    return new JwtAuthenticationToken(source, authorities);
                                }
                        )
                    )
                )
                .build();
    }
}
