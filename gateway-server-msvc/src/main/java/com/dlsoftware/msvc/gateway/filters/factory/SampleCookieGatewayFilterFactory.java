package com.dlsoftware.msvc.gateway.filters.factory;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SampleCookieGatewayFilterFactory
//        extends AbstractGatewayFilterFactory<SampleCookieGatewayFilterFactory.ConfigurationCookie> {
{
}





//
//import lombok.Data;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseCookie;
//import org.springframework.stereotype.Component;
//import reactor.core.publisher.Mono;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
/**
 * Clase que implementa filtrados en las requests o responses de manera especifica a todas
 * las solicitudes en ciertos microservicios
 */
/*
//@Slf4j
//@Component
//public class SampleCookieGatewayFilterFactory extends AbstractGatewayFilterFactory<SampleCookieGatewayFilterFactory.ConfigurationCookie> {
//
//    public SampleCookieGatewayFilterFactory() {
//        super(ConfigurationCookie.class);
//    }
//
//    @Override
//    public GatewayFilter apply(ConfigurationCookie config) {
//        return (exchange, chain) -> {
//            log.info("Ejecutando pre gateway filter " + config.message);
//            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
//                Optional.ofNullable(config.value)
//                        .ifPresent(cookie -> {
//                                        exchange.getResponse()
//                                            .addCookie(ResponseCookie.from(config.name, cookie).build());
//                                    }
//                        );
//                log.info("Ejecutando post gateway filter " + config.message);
//                exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
//            }));
//        };
//    }
//
//    /**
//     * Establece el orden que se utiliza en caso de que en el application.yml se establezcan
//     * los atributos separados por coma para ConfigurationCookie
//     * @return
//     */
//    @Override
//    public List<String> shortcutFieldOrder() {
//        return Arrays.asList("message", "name", "value");
//    }
//
//    /**
//     * Metodo que permite establecer un nombre de filtro distinto al nombre de la clase
//     * @return
//     */
//    @Override
//    public String name() {
//        return super.name(); // modificable
//    }
//
//    // Podría ser una clase externa independiente, si fuere a utilizarse en otros contextos
//    @Data
//    public static class ConfigurationCookie {
//        private String name;
//        private String value;
//        private String message;
//    }
//}

