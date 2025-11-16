package com.dlsoftware.msvc.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions.circuitBreaker;
import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.rewritePath;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.header;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;


@SpringBootApplication
public class GatewayServerMsvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayServerMsvcApplication.class, args);
	}

	@Bean
	RouterFunction<ServerResponse> routerFunction() {
		return route("msvc-products")
				.route(path("/api/products/**"), http())
				.filter(
						(request, next) -> {
							ServerRequest requestModified = ServerRequest.from(request)
									.header("message-request", "Message added to request")
									.build();
							ServerResponse response = next.handle(
									requestModified
							);

							response.headers().add(
									"message-response", "Message added to response"
							);

							return response;
						}
				)
				.filter(lb("msvc-products"))
				.filter(rewritePath("/api/products/(?<segment>.*)", "/api-products/${segment}"))
				.filter(circuitBreaker(config -> config
						.setId("products")
						.setStatusCodes("500")
						.setFallbackPath("forward:/api/items/5")
				)).build();
	}

}
