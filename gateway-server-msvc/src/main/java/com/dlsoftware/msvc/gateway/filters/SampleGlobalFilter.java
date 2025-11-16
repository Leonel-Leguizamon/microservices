package com.dlsoftware.msvc.gateway.filters;


import jakarta.servlet.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class SampleGlobalFilter implements Filter, Ordered {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        // Implementaciones que se requieran
        log.info("SampleGlobalFilter::doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}



// SE COMENTA AL REEMPLAZAR REACTIVE POR SERVLET

/*
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseCookie;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
//
///**
// * Clase que implementa filtrados en las requests o responses de manera global a todas
// * las solicitudes en todos los microservicios
// */
/*
@Slf4j
@Component
public class SampleGlobalFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        log.info("Executing global filter before PRE request");

        // Mutar el request y actualizar el exchange
        ServerHttpRequest mutatedRequest = exchange.getRequest()
                .mutate()
                .header("token", "aabbccdd")
                .build();

        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(mutatedRequest)
                .build();

        return chain.filter(mutatedExchange)
                .then(Mono.fromRunnable(() -> {
                    log.info("Executing global filter post response. Setting cookie");
                    String token = mutatedExchange.getRequest().getHeaders().getFirst("token");
                    log.info("Token: "+ token);

                    mutatedExchange.getResponse()
                            .getCookies()
                            .add("color", ResponseCookie.from("color", "red").build());
                    mutatedExchange.getResponse().getHeaders().setContentType(MediaType.TEXT_PLAIN);
                }));
    }

}*/
