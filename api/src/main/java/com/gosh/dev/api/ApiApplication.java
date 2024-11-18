package com.gosh.dev.api;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;


import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

@EnableDiscoveryClient
@SpringBootApplication
//@EnableFeignClients
public class ApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiApplication.class, args);
    }

    @Bean
    RouterFunction<ServerResponse> routes(ApiHandler apiHandler) {
        return RouterFunctions.route(
                        GET("/handler1").and(accept(MediaType.APPLICATION_JSON)), apiHandler::handler1)
                .andRoute(GET("/handler2").and(accept(MediaType.APPLICATION_JSON)), apiHandler::handler2);
    }
}