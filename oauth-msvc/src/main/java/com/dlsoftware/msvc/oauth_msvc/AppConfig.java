package com.dlsoftware.msvc.oauth_msvc;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.reactive.ReactorLoadBalancerExchangeFilterFunction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    @Bean
//    @LoadBalanced Se cambia la implementación para mantener trazabilidad en llamados a otras APIs
    WebClient webClient(
            WebClient.Builder webClientBuilder,
            ReactorLoadBalancerExchangeFilterFunction lbFunction
    ) {
        return webClientBuilder
                .baseUrl("http://users-msvc/api-users")
                .filter(lbFunction)
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
